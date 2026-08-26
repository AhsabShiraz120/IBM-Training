package com.example.auth.dto;

/**
 * AuthResponse – response body returned after a successful login.
 *
 * {
 *   "token":   "eyJhbGciOiJIUzI1NiJ9...",
 *   "type":    "Bearer",
 *   "username": "john.doe",
 *   "role":    "ROLE_USER"
 * }
 *
 * The client must send this token in the Authorization header on
 * every subsequent request to the gateway:
 *   Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...
 */
public class AuthResponse {

    private String token;
    private String type = "Bearer";
    private String username;
    private String role;

    public AuthResponse(String token, String username, String role) {
        this.token    = token;
        this.username = username;
        this.role     = role;
    }

    public String getToken()    { return token; }
    public String getType()     { return type; }
    public String getUsername() { return username; }
    public String getRole()     { return role; }
}
