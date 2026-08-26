package com.example.rabbitmqdemo.controller;

import com.example.rabbitmqdemo.service.OrderProducer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderProducer orderProducer;

    public OrderController(OrderProducer orderProducer) {
        this.orderProducer = orderProducer;
    }

    @GetMapping("/send")
    public String sendOrder(@RequestParam String message) {
        orderProducer.sendOrder(message);
        return "Order sent: " + message;
    }
}
