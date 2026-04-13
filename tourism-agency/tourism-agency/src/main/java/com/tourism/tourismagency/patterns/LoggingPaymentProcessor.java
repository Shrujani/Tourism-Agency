package com.tourism.tourismagency.patterns;

import com.tourism.tourismagency.model.Payment;
import org.springframework.stereotype.Component;

// Design Pattern: Decorator — Concrete Decorator
// Wraps BasicPaymentProcessor and adds logging behaviour
// without modifying the original class
@Component
public class LoggingPaymentProcessor implements PaymentProcessor {

    private final PaymentProcessor delegate;

    public LoggingPaymentProcessor(PaymentProcessor delegate) {
        this.delegate = delegate;
    }

    @Override
    public boolean process(Payment payment) {
        System.out.println("[PAYMENT] Processing payment for booking ID: "
                + payment.getBooking().getId()
                + " | Amount: " + payment.getAmount()
                + " | Method: " + payment.getMethod());

        boolean result = delegate.process(payment);

        System.out.println("[PAYMENT] Result: " + payment.getStatus()
                + " at " + payment.getPaidAt());
        return result;
    }
}