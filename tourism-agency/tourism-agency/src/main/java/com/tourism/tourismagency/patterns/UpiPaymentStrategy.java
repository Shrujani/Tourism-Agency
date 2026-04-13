package com.tourism.tourismagency.patterns;

import com.tourism.tourismagency.model.Payment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

// Design Pattern: Strategy (Behavioral) — Concrete Strategy
// This class is one concrete algorithm in the Strategy family.
// At runtime, PaymentStrategyContext selects this strategy when
// the customer's chosen payment method is "UPI".
// Each strategy is independently testable and open for extension
// without modifying existing code (OCP).
@Component
public class UpiPaymentStrategy implements PaymentStrategy {

    private static final Logger log = LoggerFactory.getLogger(UpiPaymentStrategy.class);

    @Override
    public String getMethodName() {
        return "UPI";
    }

    @Override
    public boolean execute(Payment payment) {
        log.info("Processing via UPI for payment id: {}, amount: {}",
                payment.getId(), payment.getAmount());
        payment.setStatus("SUCCESS");
        payment.setPaidAt(LocalDateTime.now());
        return true;
    }
}
