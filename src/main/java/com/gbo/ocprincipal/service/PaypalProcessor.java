package com.gbo.ocprincipal.service;

import org.springframework.stereotype.Component;

@Component("PAYPAL")
public class PaypalProcessor implements PaymentProcessor {

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing PayPal payment of amount: " + amount);
    }
}
