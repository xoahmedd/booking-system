package com.xopoirier.booking_system.event.internal.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.xopoirier.booking_system.event.internal.entities.TicketTier;
import com.xopoirier.booking_system.event.internal.repositories.TicketTierRepository;
import com.xopoirier.booking_system.shared.BaseService;

@Service
public class TicketTierService extends BaseService<TicketTier, Long>{
    private final TicketTierRepository ticketTierRepository;
    public TicketTierService(TicketTierRepository ticketTierRepository) {
        super(ticketTierRepository);
        this.ticketTierRepository=ticketTierRepository;
    }

    public List<TicketTier> findByEventId(Long eventId){
        return ticketTierRepository.findByEvent_EventId(eventId);
    }

}
