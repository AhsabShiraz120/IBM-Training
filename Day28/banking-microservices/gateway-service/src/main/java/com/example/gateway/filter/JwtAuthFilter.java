package com.example.gateway.filter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;

/**
 * JwtAuthFilter – Security Gatekeeper for the API Gateway
 * ─────────────────────────────────────────────────────────────
 * Runs on EVERY request as a GlobalFilter (highest precedence).
 *
 * Steps:
 *  1. Extract the Authorization: Bearer <token> header.
 *  2. Reject with 401 if missing or malformed.
 *  3. Validate the JWT signature and expiry with JJWT.
 *  4. Reject with 401 if invalid or expired.
 *  5. Forward the request with X-Auth-User header injected
 *     so downstream services can trust the caller identity.
 *
 * Paths that bypass auth:
 *  /actuator/**  – health checks do not require a token
 *  /fallback/**  – circuit breaker fallbacks are internal
 *
 * Security notes (IBM security §4 & §10):
 *  - JWT secret is read from the JWT_SECRET environment variable.
 *  - Authorization header value is never logged.
 *  - Generic 401 responses contain no debug information.
 */
@Component
public class JwtAuthFilter implements GlobalFilter, Ordered {

    private static final Logger log = LoggerFactory.getLogger(JwtAuthFilter.class);

    private static final String BEARER_PREFIX  = "Bearer ";

    private final SecretKey signingKey;

    public JwtAuthFilter(@Value("${jwt.secret}") String base64Secret) {
        byte[] decoded   = Base64.getDecoder().decode(base64Secret);
        this.signingKey  = Keys.hmacShaKeyFor(decoded);
    }

    @Override
    public int getOrder() {
        return Ordered.HIGHEST_PRECEDENCE;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String path = exchange.getRequest().getURI().getPath();

        // ── Bypass auth for health checks, fallbacks, and auth endpoints ──
        if (path.startsWith("/actuator") || path.startsWith("/fallback")
                || path.startsWith("/auth")) {
            return chain.filter(exchange);
        }

        String authHeader = exchange.getRequest()
                .getHeaders()
                .getFirst(HttpHeaders.AUTHORIZATION);

        if (authHeader == null || !authHeader.startsWith(BEARER_PREFIX)) {
            log.warn("[JWT] Request to {} rejected – missing or malformed Authorization header", path);
            return reject(exchange);
        }

        String token = authHeader.substring(BEARER_PREFIX.length());

        if (!isTokenValid(token)) {
            log.warn("[JWT] Request to {} rejected – invalid or expired token", path);
            return reject(exchange);
        }

        // ── Token is valid – extract subject and propagate identity ──
        String subject = extractSubject(token);
        log.debug("[JWT] Authenticated user='{}' → {}", subject, path);

        ServerHttpRequest mutated = exchange.getRequest()
                .mutate()
                .header("X-Auth-User", subject)
                .build();

        return chain.filter(exchange.mutate().request(mutated).build());
    }

    // ── JWT helpers ───────────────────────────────────────────────────

    private boolean isTokenValid(String token) {
        try {
            Claims claims = parseClaims(token);
            return claims.getExpiration().after(new Date());
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    private String extractSubject(String token) {
        return parseClaims(token).getSubject();
    }

    private Claims parseClaims(String token) {
        return Jwts.parser()
                .verifyWith(signingKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    private Mono<Void> reject(ServerWebExchange exchange) {
        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        // No body – generic rejection with no info disclosure
        return exchange.getResponse().setComplete();
    }
}
