package com.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FallbackController {

    @RequestMapping("/fallback/product")
    public ResponseEntity<String> CircuitBreaker() {
        return ResponseEntity.ok("Product Service is currently unavailable. Please try again later.");
    }

    @RequestMapping("/fallback/orders")
    public ResponseEntity<String> CircuitBreakerOrders() {
        return ResponseEntity.ok("Order Service is currently unavailable. Please try again later.");
    }

    @RequestMapping("/fallback/payment")
    public ResponseEntity<String> CircuitBreakerPayment() {
        return ResponseEntity.ok("Payment Service is currently unavailable. Please try again later.");
    }

}
