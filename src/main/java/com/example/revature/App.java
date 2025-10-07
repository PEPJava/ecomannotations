package com.example.revature;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
        // Demonstrate constructor injection
        PaymentProcessorConstructor constructorExample = context.getBean(PaymentProcessorConstructor.class);
        constructorExample.pay(100.0);

        // Demonstrate setter injection
        PaymentProcessorSetter setterExample = context.getBean(PaymentProcessorSetter.class);
        setterExample.pay(50.0);

        // Demonstrate field injection
        PaymentProcessorField fieldExample = context.getBean(PaymentProcessorField.class);
        fieldExample.pay(25.0);

        
        paymentProcess pp = (paymentProcess) context.getBean("payPal");
        pp.processPayment(12.5);

        ((AnnotationConfigApplicationContext) context).close();
    }
}
