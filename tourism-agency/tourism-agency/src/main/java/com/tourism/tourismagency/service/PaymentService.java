package com.tourism.tourismagency.service;

import com.tourism.tourismagency.model.Booking;
import com.tourism.tourismagency.model.Payment;
import com.tourism.tourismagency.patterns.BasicPaymentProcessor;
import com.tourism.tourismagency.patterns.LoggingPaymentProcessor;
import com.tourism.tourismagency.patterns.PaymentProcessor;
import com.tourism.tourismagency.patterns.PaymentStrategyContext;
import com.tourism.tourismagency.repository.BookingRepository;
import com.tourism.tourismagency.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// Design Principle: DIP — this class depends on abstractions (PaymentProcessor
// interface and PaymentStrategyContext), not on concrete implementations.
// Design Pattern: Strategy (Behavioral) — PaymentStrategyContext selects
// the correct payment algorithm at runtime based on payment.getMethod().
@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private BookingRepository bookingRepository;

    // Strategy pattern: context resolves the correct PaymentStrategy at runtime
    @Autowired
    private PaymentStrategyContext strategyContext;

    // Decorator pattern: LoggingPaymentProcessor wraps BasicPaymentProcessor
    private final PaymentProcessor processor =
            new LoggingPaymentProcessor(new BasicPaymentProcessor());

    public Payment makePayment(Long bookingId, String method) {
        Booking booking = bookingRepository.findById(bookingId).orElseThrow();

        Payment payment = new Payment();
        payment.setBooking(booking);
        payment.setAmount(booking.getTotalCost());
        payment.setMethod(method);

        // Strategy pattern: selects algorithm (Credit Card / UPI / Net Banking) at runtime
        strategyContext.executeStrategy(payment);

        // Decorator pattern: additional logging wrapper around the basic processor
        processor.process(payment);

        booking.setStatus("CONFIRMED");
        bookingRepository.save(booking);

        return paymentRepository.save(payment);
    }

    public Payment requestRefund(Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId).orElseThrow();
        payment.setStatus("REFUNDED");
        Booking booking = payment.getBooking();
        booking.setStatus("CANCELLED");
        bookingRepository.save(booking);
        return paymentRepository.save(payment);
    }

    public Payment getPaymentByBookingId(Long bookingId) {
        return paymentRepository.findAll().stream()
                .filter(p -> p.getBooking().getId().equals(bookingId))
                .findFirst().orElse(null);
    }
}