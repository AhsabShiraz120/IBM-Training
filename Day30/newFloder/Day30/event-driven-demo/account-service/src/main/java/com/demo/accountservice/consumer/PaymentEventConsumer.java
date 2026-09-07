package com.demo.accountservice.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PaymentEventConsumer {

    private static final Logger log = LoggerFactory.getLogger(PaymentEventConsumer.class);

    // Listens to the "payments" topic — results published by Payment Service
    @KafkaListener(topics = "payments", groupId = "account-service")
    public void handlePaymentEvent(String message) {
        if (message.startsWith("PaymentCompleted")) {
            // Saga happy path: debit the account
            log.info("Account Service: Debit account for {}", message);
        } else if (message.startsWith("PaymentFailed")) {
            // Saga compensating transaction: undo the reservation
            log.info("Account Service: Rollback transaction for {}", message);
        }
    }
}
