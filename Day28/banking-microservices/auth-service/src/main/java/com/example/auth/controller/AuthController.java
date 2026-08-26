package com.example.auth.controller;

import com.example.auth.dto.AuthRequest;
import com.example.auth.dto.AuthResponse;
import com.example.auth.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * AuthController – exposes registration and login endpoints.
 * ─────────────────────────────────────────────────────────────────
 *
 * POST /auth/register
 *   Body: { "username": "john.doe", "password": "secret123" }
 *   → Creates a new user with BCrypt-hashed password
 *   → Returns 201 Created
 *
 * POST /auth/login
 *   Body: { "username": "john.doe", "password": "secret123" }
 *   → Verifies credentials
 *   → Returns 200 OK with JWT token:
 *     { "token": "eyJhbGci...", "type": "Bearer",
 *       "username": "john.doe", "role": "ROLE_USER" }
 *
 * These endpoints bypass the Gateway's JwtAuthFilter
 * (configured in gateway application.yml: /auth/** has no auth filter).
 */
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Register a new user account.
     */
    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody AuthRequest request) {
        String message = userService.register(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of("message", message));
    }

    /**
     * Login with an existing account and receive a JWT.
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        AuthResponse response = userService.login(request);
        return ResponseEntity.ok(response);
    }
}
