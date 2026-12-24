package com.xopoirier.booking_system.event.internal.entities;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table (name="events")
@Getter
@Setter
public class Event {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "event_id")
    private Long eventId;

    @ManyToOne(optional=false)
    @JoinColumn(name = "category_id", nullable=false)
    private Category category;

    @Column(nullable=false)
    private String name;

    private String description;

    private Instant date;

    private String location;

    @Column(name = "cover_image")
    private String coverImage;

    @OneToMany(mappedBy="event")
    private List<TicketTier> ticketTiers = new ArrayList<>();

}
