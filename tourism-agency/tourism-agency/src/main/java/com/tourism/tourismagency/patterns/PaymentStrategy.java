package com.tourism.tourismagency.patterns;

import com.tourism.tourismagency.model.Payment;

// Design Pattern: Strategy (Behavioral)
// Defines a family of payment algorithms; the correct one is
// selected at runtime based on the payment method chosen by the customer.
// Each concrete strategy encapsulates one payment algorithm independently,
// making them interchangeable without altering the PaymentService.
public interface PaymentStrategy {

    /**
     * Returns the unique payment method name this strategy handles.
     * Used as the key when building the strategy map in PaymentStrategyContext.
     * e.g. "CREDIT_CARD", "UPI", "NET_BANKING"
     */
    String getMethodName();

    /**
     * Executes the payment algorithm specific to this strategy.
     *
     * @param payment the Payment object to process
     * @return true if the payment was processed successfully, false otherwise
     */
    boolean execute(Payment payment);
}
