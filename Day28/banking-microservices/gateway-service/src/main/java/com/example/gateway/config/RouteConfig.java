package com.example.gateway.config;

import com.example.gateway.filter.UserKeyResolver;
import org.springframework.cloud.gateway.filter.ratelimit.RedisRateLimiter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * RouteConfig – Programmatic Route Definitions
 * ─────────────────────────────────────────────────────────────
 * All filters declared here in Java — not split across YAML.
 *
 * IMPORTANT — Why RedisRateLimiter is NOT a @Bean:
 *   Spring's RequestRateLimiterGatewayFilterFactory auto-wires ONE
 *   RateLimiter<RedisRateLimiter.Config> bean. Registering multiple
 *   RedisRateLimiter @Beans causes:
 *     "expected single matching bean but found 3"  → startup crash.
 *   Fix: instantiate RedisRateLimiter directly inside each route
 *   using new RedisRateLimiter(replenish, burst) — not as Spring beans.
 *
 * Routes:
 *  /auth/**         → auth-service        :8081  no strip, no rate limit
 *  /account/**      → account-service     :8082  stripPrefix(1) + 5 req/s
 *  /transaction/**  → transaction-service :8083  stripPrefix(1) + CB + 3 req/s
 *  /dashboard/**    → gateway itself      :8080  1 req/s
 */
@Configuration
public class RouteConfig {

    private final UserKeyResolver userKeyResolver;

    public RouteConfig(UserKeyResolver userKeyResolver) {
        this.userKeyResolver = userKeyResolver;
    }

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()

                // ── Auth Service ───────────────────────────────────────
                // No stripPrefix — /auth/register → auth-service /auth/register
                // No rate limit  — login/register must always be reachable
                .route("auth_route", r -> r
                        .path("/auth/**")
                        .filters(f -> f
                                .addRequestHeader("X-Gateway-Source", "gateway-service")
                        )
                        .uri("http://localhost:8081")
                )

                // ── Account Service ─────────────────────────────────────
                // stripPrefix(1): /account/1/balance → /1/balance
                // Rate limit: 5 req/s steady, burst 10
                .route("account_route", r -> r
                        .path("/account/**")
                        .filters(f -> f
                                .stripPrefix(1)
                                .addRequestHeader("X-Gateway-Source", "gateway-service")
                                .addResponseHeader("X-Served-By", "account-service")
                                .requestRateLimiter(c -> c
                                        .setRateLimiter(new RedisRateLimiter(5, 10))
                                        .setKeyResolver(userKeyResolver)
                                )
                        )
                        .uri("http://localhost:8082")
                )

                // ── Transaction Service ─────────────────────────────────
                // stripPrefix(1): /transaction/1 → /1
                // CircuitBreaker: on failure → /fallback/transaction
                // Rate limit: 3 req/s steady, burst 6
                .route("transaction_route", r -> r
                        .path("/transaction/**")
                        .filters(f -> f
                                .stripPrefix(1)
                                .addRequestHeader("X-Gateway-Source", "gateway-service")
                                .addResponseHeader("X-Served-By", "transaction-service")
                                .circuitBreaker(config -> config
                                        .setName("transactionCB")
                                        .setFallbackUri("forward:/fallback/transaction")
                                )
                                .requestRateLimiter(c -> c
                                        .setRateLimiter(new RedisRateLimiter(3, 6))
                                        .setKeyResolver(userKeyResolver)
                                )
                        )
                        .uri("http://localhost:8083")
                )

                // ── Dashboard Aggregation ───────────────────────────────
                // Handled by DashboardController inside this gateway.
                // Rate limit: 1 req/s — calls 2 services internally
                .route("dashboard_route", r -> r
                        .path("/dashboard/**")
                        .filters(f -> f
                                .requestRateLimiter(c -> c
                                        .setRateLimiter(new RedisRateLimiter(1, 2))
                                        .setKeyResolver(userKeyResolver)
                                )
                        )
                        .uri("http://localhost:8080")
                )

                .build();
    }
}
