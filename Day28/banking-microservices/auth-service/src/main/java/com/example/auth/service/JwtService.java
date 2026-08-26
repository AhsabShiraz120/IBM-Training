package com.example.auth.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;

/**
 * JwtService – creates and signs JWT tokens for authenticated users.
 * ─────────────────────────────────────────────────────────────────
 * This is the ONLY place in the entire project where a JWT is CREATED.
 * The Gateway's JwtAuthFilter only VALIDATES tokens produced here.
 *
 * Token anatomy:
 *   Header  : { "alg": "HS256" }
 *   Payload : { "sub": "<username>", "role": "<role>",
 *               "iat": <issued-at>, "exp": <expiry> }
 *   Signature: HMAC-SHA256 signed with JWT_SECRET
 *
 * The same JWT_SECRET environment variable must be set on BOTH
 * auth-service (to sign) and gateway-service (to verify).
 *
 * Token expiry: 24 hours (configurable via jwt.expiration-ms).
 */
@Service
public class JwtService {

    private final SecretKey signingKey;
    private final long expirationMs;

    public JwtService(
            @Value("${jwt.secret}") String base64Secret,
            @Value("${jwt.expiration-ms:86400000}") long expirationMs) {
        byte[] decoded   = Base64.getDecoder().decode(base64Secret);
        this.signingKey  = Keys.hmacShaKeyFor(decoded);
        this.expirationMs = expirationMs;
    }

    /**
     * Generates a signed JWT for the given username and role.
     *
     * @param username the authenticated user's username (becomes the "sub" claim)
     * @param role     the user's role (e.g. "ROLE_USER")
     * @return a compact, signed JWT string
     */
    public String generateToken(String username, String role) {
        long now = System.currentTimeMillis();
        return Jwts.builder()
                .subject(username)
                .claim("role", role)
                .issuedAt(new Date(now))
                .expiration(new Date(now + expirationMs))
                .signWith(signingKey)
                .compact();
    }
}
