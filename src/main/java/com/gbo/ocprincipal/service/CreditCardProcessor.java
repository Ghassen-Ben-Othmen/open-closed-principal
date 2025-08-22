package com.gbo.ocprincipal.service;

import org.springframework.stereotype.Component;

@Component("CREDIT_CARD")
public class CreditCardProcessor implements PaymentProcessor {

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing credit card payment of amount: " + amount);
    }

}
