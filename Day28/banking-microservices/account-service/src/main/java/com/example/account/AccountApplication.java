package com.example.account;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Account Service – microservice that owns account data.
 *
 * Runs on port 8082.
 * Exposes endpoints under /account/** that are reachable
 * directly or through the gateway on port 8080.
 */
@SpringBootApplication
public class AccountApplication {

    public static void main(String[] args) {
        SpringApplication.run(AccountApplication.class, args);
    }
}
