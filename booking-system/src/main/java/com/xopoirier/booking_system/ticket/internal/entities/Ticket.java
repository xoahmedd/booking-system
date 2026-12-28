package com.xopoirier.booking_system.ticket.internal.entities;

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
@Table(name="tickets")
public class Ticket {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="ticket_id")
    private Long ticketID;

    @Column(name="booking_id")
    private Long bookingId;
    
    @Column(name="ticket_tier_id")
    private Long ticketTierId;
    
    @Column(name="qr_code_token")
    private String qrCodeToken;
    
    private String status;
    
    @Column(name="issued_at")
    private Instant issuedAt;
    
    @Column(name="scanned_at")
    private Instant scannedAt;

}
