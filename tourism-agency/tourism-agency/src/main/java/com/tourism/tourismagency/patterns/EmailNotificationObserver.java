package com.tourism.tourismagency.patterns;

import com.tourism.tourismagency.model.Booking;
import org.springframework.stereotype.Component;

// Design Pattern: Observer — Concrete Observer 1
// Sends email confirmation when a booking is created
@Component
public class EmailNotificationObserver implements BookingObserver {
    @Override
    public void onBookingCreated(Booking booking) {
        System.out.println("[EMAIL] Confirmation sent to: "
                + booking.getCustomer().getEmail()
                + " for package: " + booking.getTourPackage().getName());
    }
}