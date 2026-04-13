package com.tourism.tourismagency.patterns;

import com.tourism.tourismagency.model.Booking;

// Design Pattern: Observer (Behavioral)
// Any class that wants to react to a new booking implements this
public interface BookingObserver {
    void onBookingCreated(Booking booking);
}