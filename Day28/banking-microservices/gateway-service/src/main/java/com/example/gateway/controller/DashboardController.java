package com.example.gateway.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

/**
 * DashboardController – Response Aggregation at the Gateway
 * ─────────────────────────────────────────────────────────────
 * Aggregation means the Gateway itself calls multiple downstream
 * services, combines their responses, and returns a single unified
 * JSON result to the client.
 *
 * Without aggregation (2 calls from the client):
 *   Client → GET /account/1/balance     → account-service
 *   Client → GET /transaction/1         → transaction-service
 *
 * With aggregation (1 call from the client):
 *   Client → GET /dashboard/1
 *              Gateway internally calls both services in parallel
 *              Gateway combines results → returns one JSON response
 *
 * Benefits in a banking app:
 *  ✓ One network round-trip instead of two
 *  ✓ Client code is simpler — single API call for a full dashboard
 *  ✓ Internal service URLs stay hidden from the client
 *  ✓ Gateway can cache or rate-limit aggregated calls centrally
 *
 * Implementation note:
 *  Uses Spring WebClient (reactive, non-blocking) — correct for a
 *  WebFlux-based gateway. RestTemplate is blocking and not suitable
 *  for reactive pipelines.
 *
 * The /dashboard/** path bypasses JwtAuthFilter's outbound sub-calls
 * because the sub-calls are made directly to service ports (8082, 8083)
 * without going back through the gateway — so no Authorization header
 * is needed on the internal WebClient calls.
 */
@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private static final Logger log = LoggerFactory.getLogger(DashboardController.class);

    // ── Internal service base URLs ────────────────────────────────────
    // Call services directly (internal network) — bypass the gateway to
    // avoid a loopback and a second JWT check on internal aggregation.
    private static final String ACCOUNT_BASE     = "http://localhost:8082";
    private static final String TRANSACTION_BASE = "http://localhost:8083";

    private final WebClient webClient;

    public DashboardController(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();
    }

    /**
     * GET /dashboard/{id}
     *
     * Aggregates:
     *  1. Account balance   from account-service   GET /1/balance  (post-strip path)
     *  2. Transaction list  from transaction-service GET /1          (post-strip path)
     *
     * Returns a single combined response:
     * {
     *   "accountId"   : 1,
     *   "balance"     : { "accountId": 1, "balance": 5000.75, "currency": "USD" },
     *   "transactions": { "accountId": 1, "transactions": [...], "count": 3 }
     * }
     *
     * @param id account identifier
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<Map<String, Object>>> getDashboard(@PathVariable Long id) {
        log.info("[DASHBOARD] Aggregating account + transactions for accountId={}", id);

        // ── Call 1: account-service balance ───────────────────────────
        // Note: stripPrefix(1) stripped /account on routed calls, but here we
        // call account-service directly, so path is /{id}/balance (service's own mapping)
        Mono<Map> balanceMono = webClient.get()
                .uri(ACCOUNT_BASE + "/{id}/balance", id)
                .retrieve()
                .bodyToMono(Map.class)
                .doOnSuccess(r -> log.debug("[DASHBOARD] account-service responded for id={}", id))
                .onErrorReturn(Map.of("error", "account-service unavailable"));

        // ── Call 2: transaction-service list ──────────────────────────
        Mono<Map> transactionsMono = webClient.get()
                .uri(TRANSACTION_BASE + "/{id}", id)
                .retrieve()
                .bodyToMono(Map.class)
                .doOnSuccess(r -> log.debug("[DASHBOARD] transaction-service responded for id={}", id))
                .onErrorReturn(Map.of("error", "transaction-service unavailable"));

        // ── Aggregate: run both in parallel, combine when both complete ─
        return Mono.zip(balanceMono, transactionsMono)
                .map(tuple -> {
                    Map<String, Object> aggregated = Map.of(
                            "accountId",    id,
                            "balance",      tuple.getT1(),
                            "transactions", tuple.getT2()
                    );
                    log.info("[DASHBOARD] Aggregated response ready for accountId={}", id);
                    return ResponseEntity.ok(aggregated);
                })
                .onErrorReturn(ResponseEntity
                        .status(HttpStatus.SERVICE_UNAVAILABLE)
                        .body(Map.of(
                                "error",   "Dashboard aggregation failed",
                                "message", "One or more services are unavailable"
                        ))
                );
    }
}
