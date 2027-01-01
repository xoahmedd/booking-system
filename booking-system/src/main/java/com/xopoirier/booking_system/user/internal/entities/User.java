package com.xopoirier.booking_system.user.internal.entities;

import java.time.Instant;

import com.xopoirier.booking_system.user.api.UserRole;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="users")
public class User {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="user_id")
    private Long userID;

    @Column(name="first_name")
    private String firstName;

    @Column(name="last_name")
    private String lastName;

    private String username;

    private String email;

    @Column(name="password_hash")
    private String passwordHash;

    @Column(name="phone_number")
    private String phoneNumber;

    @Column(name="created_at")
    private Instant createdAt;

    @Column(name="updated_at")
    private Instant updatedAt;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private UserRole role;
    
    
}
