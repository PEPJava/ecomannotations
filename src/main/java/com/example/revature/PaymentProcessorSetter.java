package com.example.revature;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class PaymentProcessorSetter {
    private paymentProcess processor;

    public PaymentProcessorSetter() { }

    @Autowired
    public void setProcessor(paymentProcess processor) {
        this.processor = processor;
    }

    public void pay(double amount) {
        System.out.println("--- Setter injection (uses primary bean after setter called) ---");
        processor.processPayment(amount);
    }
}
