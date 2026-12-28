package com.xopoirier.booking_system.event.internal.entities;

import java.math.BigDecimal;
import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "ticket_tiers")
@Getter
@Setter
public class TicketTier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ticket_tier_id")
    private Long ticketTierId;

    @ManyToOne(optional=false)
    @JoinColumn(name = "event_id", nullable=false)
    private Event event;

    @Column(nullable=false, length=50)
    private String name;

    @Column(nullable=false, precision=12, scale=2)
    private BigDecimal price;

    @Column(nullable=false)
    private int capacity;
    
    @Column(name = "reserved_quantity", nullable = false)
    private int reservedQuantity = 0;

    @Column(name = "sold_quantity", nullable = false)
    private int soldQuantity = 0;
    
    @Column(name = "sales_start_date")
    private Instant salesStartDate;

    @Column(name = "sales_end_date")
    private Instant salesEndDate;

}
