package com.tourism.tourismagency.patterns;

import com.tourism.tourismagency.model.Payment;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

// Design Pattern: Decorator — Concrete Component
// Handles the core payment processing logic
@Component
public class BasicPaymentProcessor implements PaymentProcessor {
    @Override
    public boolean process(Payment payment) {
        payment.setStatus("SUCCESS");
        payment.setPaidAt(LocalDateTime.now());
        return true;
    }
}