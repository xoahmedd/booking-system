package com.xopoirier.booking_system.event.internal.repositories;

import java.time.Instant;
import java.util.List;

import com.xopoirier.booking_system.event.internal.entities.Event;
import com.xopoirier.booking_system.shared.BaseRepo;

public interface EventRepository extends BaseRepo<Event, Long>{
    
    List<Event> findByDateAfterOrderByDateDesc(Instant now);

    List<Event> findByNameContainingIgnoreCaseOrderByDateDesc(String name);

    List<Event> findByCategory_CategoryIdOrderByDateDesc(Long categoryId);
}