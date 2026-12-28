package com.xopoirier.booking_system.event.internal.services;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.xopoirier.booking_system.event.api.EventInfo;
import com.xopoirier.booking_system.event.internal.entities.TicketTier;
import com.xopoirier.booking_system.event.internal.repositories.EventRepository;
import com.xopoirier.booking_system.event.internal.repositories.TicketTierRepository;
import com.xopoirier.booking_system.shared.exceptions.NotFoundException;

@Service
public class EventInfoImplService implements EventInfo{
    private final TicketTierRepository ticketTierRepository;
    private final EventRepository eventRepository;
    public EventInfoImplService(TicketTierRepository ticketTierRepository, EventRepository eventRepository) {
        this.ticketTierRepository=ticketTierRepository;
        this.eventRepository=eventRepository;
    }

    @Override
    public BigDecimal ticketTierPrice(Long ticketTierId) {
        TicketTier ticketTier = ticketTierRepository.findById(ticketTierId).orElseThrow(() -> new NotFoundException("ticket tier not found with id: " + ticketTierId));
        return ticketTier.getPrice();
    }
    
    @Override
    public Boolean isEventAvailable(Long EventId) {
        return eventRepository.existsById(EventId);
    }

    @Override
    public Boolean isTicketTierValid(Long ticketTierId) {
        return ticketTierRepository.existsById(ticketTierId);
    }
}
