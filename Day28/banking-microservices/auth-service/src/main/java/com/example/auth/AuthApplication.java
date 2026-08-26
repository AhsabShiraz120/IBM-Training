package com.example.auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Auth Service – handles user registration, login, and JWT issuance.
 *
 * Runs on port 8081.
 * Exposes:
 *   POST /auth/register  – create a new user account
 *   POST /auth/login     – authenticate and receive a JWT
 *
 * The JWT issued here is what the Gateway's JwtAuthFilter validates
 * on every subsequent request to account-service or transaction-service.
 */
@SpringBootApplication
public class AuthApplication {

    public static void main(String[] args) {
        SpringApplication.run(AuthApplication.class, args);
    }
}
