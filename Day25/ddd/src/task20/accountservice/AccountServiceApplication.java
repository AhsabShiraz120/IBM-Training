package task20.accountservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

/**
 * AFTER: AccountService - owns the "Account" domain boundary only
 * (creating accounts and tracking balances). Identified via DDD bounded
 * context analysis: account lifecycle/balance is a cohesive concept with
 * its own invariants, independent of transaction history or notifications.
 */
@SpringBootApplication
@EnableDiscoveryClient
public class AccountServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AccountServiceApplication.class, args);
    }
}

@RestController
@RequestMapping("/accounts")
class AccountController {

    private final Map<String, Double> balances = new ConcurrentHashMap<>();

    @PostMapping("/{accountId}")
    public void createAccount(@PathVariable String accountId, @RequestParam double initialBalance) {
        balances.put(accountId, initialBalance);
    }

    @GetMapping("/{accountId}/balance")
    public double getBalance(@PathVariable String accountId) {
        return balances.getOrDefault(accountId, 0.0);
    }

    /** Called by TransactionService after it validates and records a transaction. */
    @PutMapping("/{accountId}/balance")
    public void updateBalance(@PathVariable String accountId, @RequestParam double newBalance) {
        balances.put(accountId, newBalance);
    }
}
