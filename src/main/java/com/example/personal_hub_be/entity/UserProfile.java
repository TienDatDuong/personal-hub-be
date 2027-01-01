package com.example.personal_hub_be.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="user_profiles")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false,length = 100)
    private String fullName;

    @Column(length = 20)
    private String phone;

    @Column(length = 100, unique = true)
    private String email;

    @Column(length = 20, unique = true)
    private String cccd;

    @Column(columnDefinition = "TEXT")
    private String address;

    @Column(length = 10, unique = true)
    private String role;

    @Column(name = "user_id", length = 100, nullable = false)
    private String userId;

    @Column(name = "create_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}
