package com.xopoirier.booking_system.booking.internal.entities;

import java.math.BigDecimal;
import java.time.Instant;

import com.xopoirier.booking_system.booking.api.BookingStatus;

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
@Table(name="bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="booking_id")
    private Long bookingId;

    @Column(name="user_id")
    private Long userId;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private BookingStatus status;

    @Column(name="total_amount")
    private BigDecimal totalAmount;

    @Column(name="created_at")
    private Instant createdAt;

    @Column(name="expires_at")
    private Instant expiresAt;
    
    @Column(name="confirmed_at")
    private Instant confirmedAt;

    @Column(name="cancelled_at")
    private Instant cancelledAt;

}
