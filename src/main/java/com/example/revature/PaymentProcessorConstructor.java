package com.example.revature;

import org.springframework.stereotype.Component;


@Component
public class PaymentProcessorConstructor {
    private final paymentProcess processor;

    public PaymentProcessorConstructor(paymentProcess processor) {
        this.processor = processor;
    }

    public void pay(double amount) {
        System.out.println("--- Constructor injection (uses primary bean) ---");
        processor.processPayment(amount);
    }
}
