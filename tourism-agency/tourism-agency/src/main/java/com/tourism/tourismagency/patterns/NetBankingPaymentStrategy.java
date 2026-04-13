package com.tourism.tourismagency.patterns;

import com.tourism.tourismagency.model.Payment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

// Design Pattern: Strategy (Behavioral) — Concrete Strategy
// This class is one concrete algorithm in the Strategy family.
// At runtime, PaymentStrategyContext selects this strategy when
// the customer's chosen payment method is "NET_BANKING".
// The strategy is completely self-contained — the context and
// service remain unchanged when this algorithm evolves.
@Component
public class NetBankingPaymentStrategy implements PaymentStrategy {

    private static final Logger log = LoggerFactory.getLogger(NetBankingPaymentStrategy.class);

    @Override
    public String getMethodName() {
        return "NET_BANKING";
    }

    @Override
    public boolean execute(Payment payment) {
        log.info("Processing via Net Banking for payment id: {}, amount: {}",
                payment.getId(), payment.getAmount());
        payment.setStatus("SUCCESS");
        payment.setPaidAt(LocalDateTime.now());
        return true;
    }
}
