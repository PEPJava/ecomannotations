package com.example.revature;

import org.springframework.stereotype.Component;

@Component("payPal")
public class payPal implements paymentProcess {
    private double total = 1000.0;

    public payPal() { }

    @Override
    public void processPayment(double amount) {
        if (amount <= total) {
            total -= amount;
            System.out.println("Payment of $" + amount + " processed via PayPal. Remaining balance: $" + total);
        } else {
            System.out.println("Insufficient funds for payment of $" + amount + " via PayPal.");
        }
    }
}
