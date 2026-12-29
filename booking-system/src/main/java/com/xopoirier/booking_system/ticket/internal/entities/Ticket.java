package com.xopoirier.booking_system.ticket.internal.entities;

import java.time.Instant;

import com.xopoirier.booking_system.ticket.api.TicketStatus;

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
    
    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private TicketStatus status;
    
    @Column(name="issued_at")
    private Instant issuedAt;
    
    @Column(name="scanned_at")
    private Instant scannedAt;

}
