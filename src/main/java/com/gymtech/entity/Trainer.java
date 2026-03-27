package com.gymtech.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "trainers")
public class Trainer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user; // Links to the Login User

    private String specialization; // e.g., "Yoga", "Bodybuilding"
    private String bio;
    private Double salary;
}