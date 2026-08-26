package com.example.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * GatewayApplication – single entry point for all banking microservices.
 *
 * Runs on port 8080.
 *
 * Responsibilities:
 *  - Route requests to account-service (:8082) and transaction-service (:8083)
 *  - Enforce JWT authentication via JwtAuthFilter (GlobalFilter)
 *  - Apply circuit breaker for transaction routes with fallback
 */
@SpringBootApplication
public class GatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }
}
