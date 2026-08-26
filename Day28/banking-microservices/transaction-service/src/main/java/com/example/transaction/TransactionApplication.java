package com.example.transaction;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Transaction Service – microservice that owns transaction data.
 *
 * Runs on port 8083.
 * Exposes endpoints under /transaction/** that are reachable
 * directly or through the gateway on port 8080.
 */
@SpringBootApplication
public class TransactionApplication {

    public static void main(String[] args) {
        SpringApplication.run(TransactionApplication.class, args);
    }
}
