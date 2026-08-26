package com.example.transaction.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * TransactionController
 * ─────────────────────────────────────────────────────────────
 * Handles transaction-related REST endpoints.
 *
 * @RequestMapping("/") — root mapping because the gateway's
 * stripPrefix(1) already strips /transaction before forwarding:
 *
 *   Client  →  GET /transaction/1
 *   Gateway →  strips /transaction  →  GET /1
 *   Here    →  @GetMapping("/{id}") matches /1  ✓
 *
 * Current endpoints (as seen by this service, post-strip):
 *   GET /{id}        – list of transactions for an account
 *   GET /{id}/latest – most recent transaction
 */
@RestController
@RequestMapping("/")
public class TransactionController {

    /**
     * Returns a list of transactions for the given account ID.
     *
     * @param id account identifier
     * @return list of transaction descriptions (static demo data)
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getTransactions(@PathVariable Long id) {
        List<Map<String, Object>> transactions = List.of(
                Map.of("txnId", "TXN1001", "type", "DEBIT",  "amount", 500.00,  "description", "Online Purchase"),
                Map.of("txnId", "TXN1002", "type", "CREDIT", "amount", 2000.00, "description", "Salary Credit"),
                Map.of("txnId", "TXN1003", "type", "DEBIT",  "amount", 150.00,  "description", "Utility Bill")
        );
        Map<String, Object> response = Map.of(
                "accountId",    id,
                "transactions", transactions,
                "count",        transactions.size()
        );
        return ResponseEntity.ok(response);
    }

    /**
     * Returns the latest (most recent) transaction for the given account ID.
     *
     * @param id account identifier
     * @return the most recent transaction
     */
    @GetMapping("/{id}/latest")
    public ResponseEntity<Map<String, Object>> getLatestTransaction(@PathVariable Long id) {
        Map<String, Object> txn = Map.of(
                "accountId",   id,
                "txnId",       "TXN1003",
                "type",        "DEBIT",
                "amount",      150.00,
                "description", "Utility Bill",
                "status",      "COMPLETED"
        );
        return ResponseEntity.ok(txn);
    }
}
