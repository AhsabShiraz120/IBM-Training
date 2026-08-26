package com.example.gateway.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.Map;

/**
 * FallbackController – Safety Net for the API Gateway
 * ─────────────────────────────────────────────────────────────
 * When a downstream service trips the Resilience4j circuit breaker,
 * the gateway forwards the request here instead of propagating the error.
 *
 * Returns a friendly, structured 503 response to the client.
 * No stack traces or internal hostnames are exposed (IBM security §10).
 *
 * Current fallbacks:
 *   GET /fallback/transaction  – transaction-service circuit tripped
 *   GET /fallback/account      – account-service circuit tripped
 *   GET /fallback/default      – generic fallback for any route
 */
@RestController
@RequestMapping("/fallback")
public class FallbackController {

    private static final Logger log = LoggerFactory.getLogger(FallbackController.class);

    /**
     * Fallback for the Transaction Service.
     * Triggered when the circuit for {@code transactionCB} is OPEN.
     */
    @GetMapping("/transaction")
    public Mono<ResponseEntity<Map<String, Object>>> transactionFallback() {
        log.warn("[FALLBACK] transaction-service circuit breaker is OPEN");
        return degradedResponse("transaction-service",
                "Transaction service is currently unavailable. Please try later.");
    }

    /**
     * Fallback for the Account Service.
     * Triggered when the circuit for {@code accountCB} is OPEN.
     */
    @GetMapping("/account")
    public Mono<ResponseEntity<Map<String, Object>>> accountFallback() {
        log.warn("[FALLBACK] account-service circuit breaker is OPEN");
        return degradedResponse("account-service",
                "Account service is currently unavailable. Please try later.");
    }

    /** Generic fallback for any unregistered route. */
    @GetMapping("/default")
    public Mono<ResponseEntity<Map<String, Object>>> defaultFallback() {
        log.warn("[FALLBACK] default circuit breaker triggered");
        return degradedResponse("unknown",
                "The requested service is temporarily unavailable. Please try later.");
    }

    // ── helper ───────────────────────────────────────────────────────

    private Mono<ResponseEntity<Map<String, Object>>> degradedResponse(
            String service, String message) {
        Map<String, Object> body = Map.of(
                "timestamp", Instant.now().toString(),
                "status",    503,
                "error",     "Service Unavailable",
                "service",   service,
                "message",   message
        );
        return Mono.just(ResponseEntity
                .status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(body));
    }
}
