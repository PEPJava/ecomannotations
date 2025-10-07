package com.example.revature;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class PaymentProcessorField {
    @Autowired
    private paymentProcess processor;

    public void pay(double amount) {
        System.out.println("--- Field injection (uses primary bean) ---");
        processor.processPayment(amount);
    }
}
