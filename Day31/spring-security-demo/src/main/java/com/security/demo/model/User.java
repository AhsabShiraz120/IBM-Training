package com.security.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

/**
 * Step 4 – User entity / model.
 *
 * WHY each field matters for security:
 *  - @NotBlank  → server-side input validation (OWASP A03 – Injection defence)
 *  - password   → stored as BCrypt hash, NEVER plain-text (OWASP A02)
 *  - role       → drives role-based access control (RBAC) in SecurityConfig
 */
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Username must not be blank")
    @Column(unique = true, nullable = false)
    private String username;

    @NotBlank(message = "Password must not be blank")
    @Column(nullable = false)
    private String password;   // stored as BCrypt hash – see UserService

    @Column(nullable = false)
    private String role;       // e.g. "ROLE_USER" or "ROLE_ADMIN"

    // ── constructors ──────────────────────────────────────────────────────────

    public User() {}

    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role     = role;
    }

    // ── getters / setters ─────────────────────────────────────────────────────

    public Long   getId()       { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRole()     { return role; }

    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setRole(String role)         { this.role = role; }
}
