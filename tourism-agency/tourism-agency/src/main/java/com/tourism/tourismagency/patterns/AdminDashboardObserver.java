package com.tourism.tourismagency.patterns;

import com.tourism.tourismagency.model.Booking;
import org.springframework.stereotype.Component;

// Design Pattern: Observer — Concrete Observer 2
// Updates admin dashboard when a booking is created
@Component
public class AdminDashboardObserver implements BookingObserver {
    @Override
    public void onBookingCreated(Booking booking) {
        System.out.println("[ADMIN] Dashboard updated — New booking #"
                + booking.getId()
                + " | Customer: " + booking.getCustomer().getName()
                + " | Status: " + booking.getStatus());
    }
}