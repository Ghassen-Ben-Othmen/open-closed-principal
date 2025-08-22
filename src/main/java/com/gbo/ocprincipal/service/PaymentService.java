package com.gbo.ocprincipal.service;

import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final Map<String, PaymentProcessor> paymentProcessors;

    public PaymentService(Map<String, PaymentProcessor> paymentProcessors) {
        this.paymentProcessors = paymentProcessors;
    }

    public void processPayment(PaymentProcessorType type, double amount) throws IllegalArgumentException {
        PaymentProcessor processor = paymentProcessors.get(type.name());

        if (processor == null) {
            throw new IllegalArgumentException("No payment processor found for type: " + type);
        }

        processor.processPayment(amount);
    }
}
