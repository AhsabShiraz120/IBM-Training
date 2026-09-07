package com.demo.paymentservice.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class PaymentConsumer {

    private static final Logger log = LoggerFactory.getLogger(PaymentConsumer.class);

    private final KafkaTemplate<String, String> kafkaTemplate;

    public PaymentConsumer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    // Listens to the "transactions" topic — same topic Transaction Service publishes to
    @KafkaListener(topics = "transactions", groupId = "payment-service")
    public void processTransaction(String message) {
        log.info("Payment Service received: {}", message);

        // Randomly simulate success or failure (50/50)
        boolean success = new Random().nextBoolean();

        if (success) {
            kafkaTemplate.send("payments", "PaymentCompleted:" + message);
            log.info("Payment completed for: {}", message);
        } else {
            kafkaTemplate.send("payments", "PaymentFailed:" + message);
            log.info("Payment failed for: {}", message);
        }
    }
}
