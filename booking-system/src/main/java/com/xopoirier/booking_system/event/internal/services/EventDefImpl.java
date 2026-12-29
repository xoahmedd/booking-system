package com.xopoirier.booking_system.event.internal.services;

import org.springframework.stereotype.Service;

import com.xopoirier.booking_system.event.api.EventDef;
import com.xopoirier.booking_system.event.internal.entities.TicketTier;
import com.xopoirier.booking_system.event.internal.repositories.TicketTierRepository;
import com.xopoirier.booking_system.shared.exceptions.NotFoundException;

@Service
public class EventDefImpl implements EventDef{
    private final TicketTierRepository ticketTierRepository;
    public EventDefImpl(TicketTierRepository ticketTierRepository) {
        this.ticketTierRepository=ticketTierRepository;
    }

    @Override
    public Long getEventIdByTicketTierId(Long ticketTierId) {
    TicketTier ticketTier = ticketTierRepository.findById(ticketTierId)
        .orElseThrow(() -> new NotFoundException("Ticket tier not found"));

    return ticketTier.getEvent().getEventId();
}
    
}
