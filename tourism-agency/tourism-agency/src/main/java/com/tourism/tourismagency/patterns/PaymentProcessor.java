package com.tourism.tourismagency.patterns;

import com.tourism.tourismagency.model.Payment;

// Design Pattern: Decorator (Structural)
// This interface is the component that both the concrete
// and decorator implementations will implement
public interface PaymentProcessor {
    boolean process(Payment payment);
}