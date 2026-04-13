package com.tourism.tourismagency.model;

import com.tourism.tourismagency.model.Hotel;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "bookings")
@Data
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "package_id")
    private TourPackage tourPackage;

    @ManyToOne
    @JoinColumn(name = "hotel_id")
    private Hotel hotel;

    private LocalDate bookingDate;
    private LocalDate travelDate;
    private String status; // PENDING, CONFIRMED, CANCELLED
    private Integer numberOfPeople;
    private Double totalCost;
}