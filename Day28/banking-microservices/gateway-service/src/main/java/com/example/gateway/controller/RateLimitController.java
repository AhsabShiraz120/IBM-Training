package com.example.gateway.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.Map;

/**
 * RateLimitController – Throttling Error Handler
 * ─────────────────────────────────────────────────────────────
 *
 * Spring Cloud Gateway automatically returns HTTP 429 Too Many Requests
 * when a client exceeds the rate limit defined in application.yml.
 *
 * By default, the 429 response has no body — which is not helpful
 * for API clients. This controller provides a clean, structured JSON
 * response that clients can parse and display to their users.
 *
 * How it is triggered:
 *   application.yml route filter:
 *     - name: RequestRateLimiter
 *       args:
 *         ...
 *   When the Redis token bucket is empty → Gateway forwards to
 *   this endpoint via: forward:/rate-limit-error
 *
 * Rate limits in this banking system:
 *   /account/**     → 5 requests/sec  (burst: 10)
 *   /transaction/** → 3 requests/sec  (burst:  6)
 *   /dashboard/**   → 1 request/sec   (burst:  2)
 */
@RestController
public class RateLimitController {

    private static final Logger log = LoggerFactory.getLogger(RateLimitController.class);

    /**
     * Returns a structured 429 response with retry guidance.
     * Called by the gateway when a client's token bucket is empty.
     */
    @GetMapping("/rate-limit-error")
    public Mono<ResponseEntity<Map<String, Object>>> rateLimitError() {
        log.warn("[RATE-LIMIT] Client exceeded request limit → 429");

        Map<String, Object> body = Map.of(
                "timestamp", Instant.now().toString(),
                "status",    429,
                "error",     "Too Many Requests",
                "message",   "You have exceeded the allowed request limit. Please try again later.",
                "hint",      "Reduce your request frequency or contact support for a higher limit."
        );

        return Mono.just(ResponseEntity
                .status(HttpStatus.TOO_MANY_REQUESTS)
                .body(body));
    }
}
