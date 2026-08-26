package com.example.gateway.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/**
 * UserKeyResolver – identifies each client for rate-limit bucketing.
 * ─────────────────────────────────────────────────────────────────
 *
 * Spring Cloud Gateway's RequestRateLimiter needs a "key" per client
 * so it can track how many requests each one has made.
 * This class decides what that key is.
 *
 * Strategy (in priority order):
 *
 *  1. JWT Bearer token is present in Authorization header
 *     → use the token itself as the key
 *     → every unique logged-in user gets their own bucket
 *     → a shared IP (e.g. corporate proxy, NAT) won't collapse
 *       multiple users into one bucket
 *
 *  2. No token (unauthenticated, or /auth/** path before login)
 *     → fall back to client IP address
 *     → still rate-limited, just coarser granularity
 *
 * Redis stores one counter key per resolved value:
 *   "request_rate_limiter.{key}.tokens"   ← remaining tokens
 *   "request_rate_limiter.{key}.timestamp" ← last refill time
 *
 * Bean name "userKeyResolver" is referenced in application.yml:
 *   key-resolver: "#{@userKeyResolver}"
 */
@Component("userKeyResolver")
public class UserKeyResolver implements KeyResolver {

    private static final Logger log = LoggerFactory.getLogger(UserKeyResolver.class);

    private static final String BEARER_PREFIX = "Bearer ";

    @Override
    public Mono<String> resolve(ServerWebExchange exchange) {
        String authHeader = exchange.getRequest()
                .getHeaders()
                .getFirst("Authorization");

        // ── Strategy 1: JWT token present → use it as bucket key ──────
        if (authHeader != null && authHeader.startsWith(BEARER_PREFIX)) {
            String token = authHeader.substring(BEARER_PREFIX.length());
            log.debug("[RATE-LIMIT] Key resolved from JWT token for path={}",
                    exchange.getRequest().getURI().getPath());
            return Mono.just(token);
        }

        // ── Strategy 2: No token → fall back to client IP ──────────────
        String ip = exchange.getRequest().getRemoteAddress() != null
                ? exchange.getRequest().getRemoteAddress().getAddress().getHostAddress()
                : "unknown";

        log.debug("[RATE-LIMIT] Key resolved from IP={} for path={}",
                ip, exchange.getRequest().getURI().getPath());
        return Mono.just(ip);
    }
}
