package com.gymtech.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
@Table(name = "members")
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user; // Links to the Login User

    private String phoneNumber;
    private String address;
    private String gender;
    private LocalDate dateOfBirth;
    private LocalDate joinDate;
}