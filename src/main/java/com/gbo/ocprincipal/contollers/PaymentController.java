package com.gbo.ocprincipal.contollers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gbo.ocprincipal.service.PaymentProcessorType;
import com.gbo.ocprincipal.service.PaymentService;

@RestController
@RequestMapping("/process")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("")
    public ResponseEntity<String> processPayment(@RequestParam PaymentProcessorType type, @RequestParam double amount) {
        try {
            paymentService.processPayment(type, amount);

            return ResponseEntity.ok("Payment processed successfully for type: " + type + " with amount: " + amount);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body("Invalid Arguments");
        }
    }
}
