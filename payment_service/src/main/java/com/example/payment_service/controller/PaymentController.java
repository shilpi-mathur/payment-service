package com.example.payment_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.payment_service.service.PaymentService;
import io.micrometer.common.lang.NonNull;
import jakarta.validation.Valid;

import com.example.payment_service.entity.PaymentEntity;


@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;
    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping
    public String test() {
        return "Payment service running";
    }

    @GetMapping("/all")
    public ResponseEntity<String> getAllPayments() {
        // Placeholder implementation
        return ResponseEntity.ok("List of all payments");
    }   
    
    @GetMapping("/{id}")
    public ResponseEntity<String> getPaymentById(@PathVariable Long id) {
        // Placeholder implementation
        return ResponseEntity.ok("Payment details for ID: " + id);
    }

    @PostMapping
    public ResponseEntity<PaymentEntity> createPayment(@Valid @NonNull @RequestBody PaymentEntity payment) {
        PaymentEntity savedPayment = paymentService.save(payment);
            return ResponseEntity.ok(savedPayment);
        }   

    @GetMapping("/order/{orderId}")
    public ResponseEntity<String> getPaymentByOrderId(@PathVariable Long orderId) {
        // Placeholder implementation
        return ResponseEntity.ok("Payment details for Order ID: " + orderId);
    }
}
