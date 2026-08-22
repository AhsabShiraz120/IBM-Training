package task20.transactionservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

/**
 * AFTER: TransactionService - owns deposit/withdraw processing and
 * transaction history. Depends on AccountService (via its published REST
 * API / service discovery) to read and update balances, instead of
 * sharing a database table directly - keeping the two bounded contexts
 * loosely coupled.
 */
@SpringBootApplication
@EnableDiscoveryClient
public class TransactionServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(TransactionServiceApplication.class, args);
    }

    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}

@RestController
@RequestMapping("/transactions")
class TransactionController {

    private final RestTemplate restTemplate;
    private final List<String> transactionLog = new ArrayList<>();

    TransactionController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @PostMapping("/{accountId}/deposit")
    public void deposit(@PathVariable String accountId, @RequestParam double amount) {
        // Service discovery: "account-service" is resolved via Eureka, not a hardcoded host.
        double currentBalance = restTemplate.getForObject(
                "http://account-service/accounts/" + accountId + "/balance", Double.class);
        double newBalance = currentBalance + amount;
        restTemplate.put("http://account-service/accounts/" + accountId
                + "/balance?newBalance=" + newBalance, null);
        transactionLog.add("DEPOSIT " + accountId + " " + amount);
    }

    @PostMapping("/{accountId}/withdraw")
    public void withdraw(@PathVariable String accountId, @RequestParam double amount) {
        double currentBalance = restTemplate.getForObject(
                "http://account-service/accounts/" + accountId + "/balance", Double.class);
        if (amount > currentBalance) {
            throw new IllegalStateException("Insufficient funds for account " + accountId);
        }
        double newBalance = currentBalance - amount;
        restTemplate.put("http://account-service/accounts/" + accountId
                + "/balance?newBalance=" + newBalance, null);
        transactionLog.add("WITHDRAW " + accountId + " " + amount);
    }

    @GetMapping("/{accountId}/history")
    public List<String> history(@PathVariable String accountId) {
        return transactionLog.stream().filter(entry -> entry.contains(accountId)).toList();
    }
}
