package com.orderservice;

public class OrderService {
    private final PaymentService paymentService;

    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void placeOrder(String itemName, double amount) {
        System.out.println("Placing order for: " + itemName);
        paymentService.pay(amount);
    }
}
