package com.tourism.tourismagency.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Data
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;

    private Double amount;
    private String method; // CREDIT_CARD, UPI, NET_BANKING
    private String status; // SUCCESS, FAILED, REFUNDED
    private LocalDateTime paidAt;
}