package com.example.personal_hub_be.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "vehicles")
@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
public class Vehicles {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserProfile user;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(name = "license_plate", nullable = false, length = 20,unique = true)
    private String licensePlate;

    @Column(name = "current_odo")
    private Integer currentOdo;
}
