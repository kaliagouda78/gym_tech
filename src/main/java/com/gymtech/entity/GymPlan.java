package com.gymtech.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "gym_plans")
public class GymPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String planName; // e.g., "Gold Membership"

    @Column(nullable = false)
    private Double price;    // e.g., 50.00

    private Integer durationInMonths; // e.g., 1, 6, 12

    @Column(length = 500)
    private String description; // e.g., "Access to gym + sauna"
}