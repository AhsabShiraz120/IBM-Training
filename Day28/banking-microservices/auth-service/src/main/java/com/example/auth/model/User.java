package com.example.auth.model;

import jakarta.persistence.*;

/**
 * User – JPA entity that stores registered banking users.
 *
 * Password is stored as a BCrypt hash — never in plaintext.
 * Table name is "bank_user" to avoid collision with reserved SQL keyword "user".
 */
@Entity
@Table(name = "bank_user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    /** BCrypt hash of the user's password — never stored as plaintext. */
    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role;   // e.g. "ROLE_USER", "ROLE_ADMIN"

    // ── Constructors ──────────────────────────────────────────────────

    public User() {}

    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role     = role;
    }

    // ── Getters & Setters ─────────────────────────────────────────────

    public Long getId()                  { return id; }
    public void setId(Long id)           { this.id = id; }

    public String getUsername()          { return username; }
    public void setUsername(String u)    { this.username = u; }

    public String getPassword()          { return password; }
    public void setPassword(String p)    { this.password = p; }

    public String getRole()              { return role; }
    public void setRole(String role)     { this.role = role; }
}
