package com.xopoirier.booking_system.payment.internal.entities;

import java.math.BigDecimal;
import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="payments")
public class Payment {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="payment_id")
    private Long paymentId;

    @Column(name="booking_id")
    private Long bookingId;

    private BigDecimal amount;

    private String currency;

    private String status;

    @Column(name="payment_method")
    private String paymentMethod;

    @Column(name="transaction_reference")
    private String transactionReference;

    @Column(name="created_at")
    private Instant createdAt;

    @Column(name="paid_at")
    private Instant paidAt;
    
}
