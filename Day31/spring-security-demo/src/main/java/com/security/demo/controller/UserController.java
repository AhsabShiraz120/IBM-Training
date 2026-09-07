package com.security.demo.controller;

import com.security.demo.service.UserService;
import com.security.demo.util.JwtUtil;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

/**
 * Step 7 – REST Controller.
 *
 * Uses @RequestBody (JSON) instead of @RequestParam (form fields).
 * WHY: Postman's default is to send JSON in the Body → raw → JSON tab.
 *      @RequestParam requires form-urlencoded which is easy to forget.
 *      JSON body is the standard for REST APIs.
 */
@RestController
@RequestMapping("/api")
public class UserController {

    private final JwtUtil               jwtUtil;
    private final AuthenticationManager authManager;
    private final UserService           userService;

    public UserController(JwtUtil jwtUtil,
                          AuthenticationManager authManager,
                          UserService userService) {
        this.jwtUtil     = jwtUtil;
        this.authManager = authManager;
        this.userService = userService;
    }

    // ── Inner request DTOs ────────────────────────────────────────────────────
    // Simple static records to hold the JSON body fields.
    // @NotBlank validates on the way in – rejects blank/null values (OWASP A03).

    record RegisterRequest(
            @NotBlank(message = "Username is required") String username,
            @NotBlank(message = "Password is required") String password,
            String role   // optional – defaults to ROLE_USER if not sent
    ) {}

    record LoginRequest(
            @NotBlank(message = "Username is required") String username,
            @NotBlank(message = "Password is required") String password
    ) {}

    // ── Public endpoint – no authentication required ──────────────────────────
    @GetMapping("/public/hello")
    public String publicHello() {
        return "Hello World - Public!";
    }

    // ── Authenticated endpoint – any valid user ───────────────────────────────
    @GetMapping("/user/hello")
    public String userHello() {
        return "Hello User - Authenticated!";
    }

    // ── Admin endpoint – ROLE_ADMIN enforced by SecurityConfig ───────────────
    @GetMapping("/admin/hello")
    public String adminHello() {
        return "Hello Admin - Restricted!";
    }

    // ── Register a new user ───────────────────────────────────────────────────
    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody RegisterRequest req) {
        String role = (req.role() != null && !req.role().isBlank()) ? req.role() : "ROLE_USER";
        userService.registerUser(req.username(), req.password(), role);
        return ResponseEntity.ok("User registered successfully");
    }

    // ── Login: validate credentials → return JWT ─────────────────────────────
    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginRequest req) {
        try {
            // AuthenticationManager verifies password against BCrypt hash in DB
            authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(req.username(), req.password()));

            // Credentials valid → issue a signed JWT
            String token = jwtUtil.generateToken(req.username());
            return ResponseEntity.ok(token);

        } catch (AuthenticationException ex) {
            // Generic 401 – never reveal which field was wrong (OWASP A07)
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }
}
