package task20.monolith;

import java.util.HashMap;
import java.util.Map;

/**
 * BEFORE: monolithic BankingApplication.
 *
 * Account management, transaction processing, and notifications are all
 * mixed together in a single class. This makes independent scaling,
 * deployment, and domain ownership impossible - a change to notification
 * logic requires redeploying the whole banking application, and a spike
 * in transaction volume forces scaling account management too.
 */
public class BankingApplication {

    private final Map<String, Double> accountBalances = new HashMap<>();

    public void createAccount(String accountId, double initialBalance) {
        accountBalances.put(accountId, initialBalance);
        sendNotification(accountId, "Account created with balance " + initialBalance);
    }

    public void deposit(String accountId, double amount) {
        double newBalance = accountBalances.getOrDefault(accountId, 0.0) + amount;
        accountBalances.put(accountId, newBalance);
        logTransaction(accountId, "DEPOSIT", amount);
        sendNotification(accountId, "Deposited " + amount + ", new balance " + newBalance);
    }

    public void withdraw(String accountId, double amount) {
        double currentBalance = accountBalances.getOrDefault(accountId, 0.0);
        if (amount > currentBalance) {
            throw new IllegalStateException("Insufficient funds for account " + accountId);
        }
        double newBalance = currentBalance - amount;
        accountBalances.put(accountId, newBalance);
        logTransaction(accountId, "WITHDRAW", amount);
        sendNotification(accountId, "Withdrew " + amount + ", new balance " + newBalance);
    }

    public double getBalance(String accountId) {
        return accountBalances.getOrDefault(accountId, 0.0);
    }

    private void logTransaction(String accountId, String type, double amount) {
        System.out.println("[Transaction] account=" + accountId + " type=" + type + " amount=" + amount);
    }

    private void sendNotification(String accountId, String message) {
        System.out.println("[Notification] to account=" + accountId + ": " + message);
    }
}
