package com.tourism.tourismagency.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tour_packages")
@Data
public class TourPackage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private Double price;
    private Integer durationDays;
    private String destination;
    private Boolean available;
}