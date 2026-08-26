package com.example.rabbitmqdemo.service;

import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    private final AmqpTemplate amqpTemplate;

    public OrderProducer(AmqpTemplate amqpTemplate) {
        this.amqpTemplate = amqpTemplate;
    }

    public void sendOrder(String order) {
        amqpTemplate.convertAndSend("orderExchange", "newOrder", order);
        System.out.println("Sent: " + order);
    }
}
