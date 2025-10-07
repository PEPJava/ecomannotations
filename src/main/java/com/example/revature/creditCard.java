package com.example.revature;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("creditCard")
@Primary
public class creditCard implements paymentProcess {
    private double total = 1000.0;

    public creditCard() { }

    @Override
    public void processPayment(double amount) {
        if (amount <= total) {
            total -= amount;
            System.out.println("[CreditCard] Payment of $" + amount + " processed. Remaining balance: $" + total);
        } else {
            System.out.println("[CreditCard] Insufficient funds for payment of $" + amount);
        }
    }
}