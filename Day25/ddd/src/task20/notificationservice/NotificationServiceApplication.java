package task20.notificationservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.web.bind.annotation.*;

/**
 * AFTER: NotificationService - owns sending account/transaction
 * notifications. Decoupled entirely from account balance storage and
 * transaction processing logic; it only needs to know "what happened"
 * and "who to notify" (e.g. via an event received from other services).
 */
@SpringBootApplication
@EnableDiscoveryClient
public class NotificationServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(NotificationServiceApplication.class, args);
    }
}

@RestController
@RequestMapping("/notifications")
class NotificationController {

    @PostMapping("/{accountId}")
    public void notify(@PathVariable String accountId, @RequestParam String message) {
        // In a real system this would send an email/SMS/push notification.
        System.out.println("[Notification] to account=" + accountId + ": " + message);
    }
}
