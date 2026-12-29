package com.xopoirier.booking_system.event.internal.repositories;

import java.util.List;

import com.xopoirier.booking_system.event.internal.entities.TicketTier;
import com.xopoirier.booking_system.shared.BaseRepo;

public interface TicketTierRepository extends BaseRepo<TicketTier, Long>{
    
    List<TicketTier> findByEvent_EventId(Long eventId);

    long deleteByEvent_EventId(Long eventId);

}
