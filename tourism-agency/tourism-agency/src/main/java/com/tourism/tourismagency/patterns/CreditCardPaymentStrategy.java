package com.tourism.tourismagency.patterns;

import com.tourism.tourismagency.model.Payment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

// Design Pattern: Strategy (Behavioral) — Concrete Strategy
// This class is one concrete algorithm in the Strategy family.
// At runtime, PaymentStrategyContext selects this strategy when
// the customer's chosen payment method is "CREDIT_CARD".
// Swapping or adding methods requires only adding a new @Component
// that implements PaymentStrategy — no changes to PaymentService needed.
@Component
public class CreditCardPaymentStrategy implements PaymentStrategy {

    private static final Logger log = LoggerFactory.getLogger(CreditCardPaymentStrategy.class);

    @Override
    public String getMethodName() {
        return "CREDIT_CARD";
    }

    @Override
    public boolean execute(Payment payment) {
        log.info("Processing via Credit Card for payment id: {}, amount: {}",
                payment.getId(), payment.getAmount());
        payment.setStatus("SUCCESS");
        payment.setPaidAt(LocalDateTime.now());
        return true;
    }
}
