package com.tourism.tourismagency.patterns;

import com.tourism.tourismagency.model.Booking;
import com.tourism.tourismagency.model.Customer;
import com.tourism.tourismagency.model.Hotel;
import com.tourism.tourismagency.model.TourPackage;
import java.time.LocalDate;

// Design Pattern: Factory (Creational)
// Centralises the creation of Booking objects so no controller
// or service needs to know the construction details
public class BookingFactory {

    public static Booking createBooking(Customer customer,
                                        TourPackage tourPackage,
                                        Hotel hotel,
                                        LocalDate travelDate,
                                        int numberOfPeople) {
        Booking booking = new Booking();
        booking.setCustomer(customer);
        booking.setTourPackage(tourPackage);
        booking.setHotel(hotel);
        booking.setTravelDate(travelDate);
        booking.setNumberOfPeople(numberOfPeople);
        booking.setBookingDate(LocalDate.now());
        booking.setStatus("PENDING");
        return booking;
    }
}