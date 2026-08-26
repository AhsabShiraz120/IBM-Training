package com.example.account.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * AccountController
 * ─────────────────────────────────────────────────────────────
 * Handles account-related REST endpoints.
 *
 * @RequestMapping("/") — root mapping because the gateway's
 * stripPrefix(1) already strips /account before forwarding:
 *
 *   Client  →  GET /account/1/balance
 *   Gateway →  strips /account  →  GET /1/balance
 *   Here    →  @GetMapping("/{id}/balance") matches /1/balance  ✓
 *
 * Current endpoints (as seen by this service, post-strip):
 *   GET /{id}/balance  – account balance
 *   GET /{id}          – account summary
 */
@RestController
@RequestMapping("/")
public class AccountController {

    /**
     * Returns the current balance for the given account ID.
     *
     * @param id account identifier
     * @return balance as a Double (static demo value)
     */
    @GetMapping("/{id}/balance")
    public ResponseEntity<Map<String, Object>> getBalance(@PathVariable Long id) {
        Map<String, Object> response = Map.of(
                "accountId", id,
                "balance",   5000.75,
                "currency",  "USD"
        );
        return ResponseEntity.ok(response);
    }

    /**
     * Returns a summary of the account.
     *
     * @param id account identifier
     * @return account summary map
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getAccount(@PathVariable Long id) {
        Map<String, Object> response = Map.of(
                "accountId",   id,
                "accountType", "SAVINGS",
                "holder",      "John Doe",
                "status",      "ACTIVE",
                "balance",     5000.75
        );
        return ResponseEntity.ok(response);
    }
}
