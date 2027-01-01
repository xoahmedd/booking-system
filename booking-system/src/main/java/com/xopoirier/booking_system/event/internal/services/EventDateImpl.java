package com.xopoirier.booking_system.event.internal.services;

import java.time.Instant;

import org.springframework.stereotype.Service;

import com.xopoirier.booking_system.event.api.EventDate;
import com.xopoirier.booking_system.event.internal.entities.Event;
import com.xopoirier.booking_system.event.internal.repositories.EventRepository;
import com.xopoirier.booking_system.shared.exceptions.NotFoundException;

@Service
public class EventDateImpl implements EventDate{
    private final EventRepository eventRepository;
    public EventDateImpl(EventRepository eventRepository) {
        this.eventRepository=eventRepository;
    }

    @Override
    public Instant getEventDate(Long eventId) {
        Event event = eventRepository.findById(eventId).orElseThrow(()->new NotFoundException("event not found with id: " + eventId));
        return event.getDate();
    }

    @Override
    public Instant getEventDateByTicketTierId(Long ticketTierId) {
        Event event = eventRepository.findByTicketTiers_TicketTierId(ticketTierId).orElseThrow(()->new NotFoundException("event not found with id: " + ticketTierId));
        return event.getDate();
    }
    
    
}
