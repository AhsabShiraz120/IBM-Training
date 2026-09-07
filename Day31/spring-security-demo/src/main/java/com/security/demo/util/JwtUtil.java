package com.security.demo.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/**
 * Step 6 – JWT Utility.
 *
 * WHY JWT?
 *  Stateless authentication: the server does NOT keep a session table.
 *  Every request carries a signed token; the server just verifies the
 *  signature and reads the claims – scales to microservices easily.
 *
 * Security improvements vs the slide example:
 *  1. Secret read from application.properties (not hard-coded) → OWASP A02
 *  2. jjwt 0.12.x modern API (Keys.hmacShaKeyFor) replaces deprecated calls
 *  3. 30-minute expiry limits the blast radius of a stolen token
 */
@Component
public class JwtUtil {

    // Secret injected from application.properties / env var – never hard-coded
    @Value("${app.jwt.secret}")
    private String secret;

    // Token validity: 30 minutes in milliseconds
    private static final long EXPIRY_MS = 1000L * 60 * 30;

    // ── helper: build a type-safe signing key ─────────────────────────────────
    private SecretKey signingKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * Generate a signed JWT for the given username.
     * Payload (claims): sub = username, iat = now, exp = now + 30 min.
     */
    public String generateToken(String username) {
        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRY_MS))
                .signWith(signingKey())
                .compact();
    }

    /**
     * Parse and validate the token; return the subject (username).
     * Throws JwtException if the token is expired or tampered with.
     */
    public String extractUsername(String token) {
        Claims claims = Jwts.parser()
                .verifyWith(signingKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return claims.getSubject();
    }
}
