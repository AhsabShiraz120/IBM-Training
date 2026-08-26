package com.example.auth.dto;

/**
 * AuthRequest – request body for both /auth/register and /auth/login.
 *
 * {
 *   "username": "john.doe",
 *   "password": "secret123"
 * }
 */
public class AuthRequest {

    private String username;
    private String password;

    public AuthRequest() {}

    public AuthRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
