package com.tourism.tourismagency.patterns;

import com.tourism.tourismagency.model.Payment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

// Design Pattern: Strategy (Behavioral) — Context
// This class acts as the "Context" in the Strategy pattern.
// It holds a map of all available PaymentStrategy implementations
// (injected by Spring at startup) and selects the correct one at
// runtime based on payment.getMethod(). This decouples the
// PaymentService from knowing which algorithm to use — it simply
// delegates to this context, which resolves the strategy dynamically.
@Component
public class PaymentStrategyContext {

    private static final Logger log = LoggerFactory.getLogger(PaymentStrategyContext.class);

    // Map<methodName, strategy> — e.g. "CREDIT_CARD" -> CreditCardPaymentStrategy
    private final Map<String, PaymentStrategy> strategies;

    /**
     * Spring injects every @Component that implements PaymentStrategy into this list.
     * The constructor builds a lookup map keyed by getMethodName(), so new methods
     * can be added simply by creating a new @Component — zero changes here needed.
     */
    public PaymentStrategyContext(List<PaymentStrategy> strategyList) {
        this.strategies = strategyList.stream()
                .collect(Collectors.toMap(PaymentStrategy::getMethodName, Function.identity()));
        log.info("PaymentStrategyContext initialized with strategies: {}", strategies.keySet());
    }

    /**
     * Resolves and executes the payment strategy matching payment.getMethod().
     * Falls back to CREDIT_CARD if the method is unrecognised.
     *
     * @param payment the Payment to process
     * @return true if the chosen strategy processed successfully
     */
    public boolean executeStrategy(Payment payment) {
        PaymentStrategy strategy = strategies.getOrDefault(
                payment.getMethod(),
                strategies.get("CREDIT_CARD"));

        log.info("Resolved strategy '{}' for method '{}'",
                strategy.getMethodName(), payment.getMethod());

        return strategy.execute(payment);
    }
}
