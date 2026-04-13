package com.tourism.tourismagency.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tour_guides")
@Data
public class TourGuide {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String phone;
    private String specialization;

    @ManyToOne
    @JoinColumn(name = "assigned_tour_id")
    private TourPackage assignedTour;
}