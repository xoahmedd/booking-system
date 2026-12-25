package com.xopoirier.booking_system.event.internal.repositories;

import java.time.Instant;
import java.util.List;

import com.xopoirier.booking_system.event.internal.entities.Event;
import com.xopoirier.booking_system.shared.BaseRepo;

public interface EventRepository extends BaseRepo<Event, Long>{
    
    List<Event> findByDateAfterOrderByDateAsc(Instant now);

    List<Event> findByNameContainingIgnoreCaseAndDateAfterOrderByDateAsc(String name, Instant now);

    List<Event> findByCategory_CategoryIdAndDateAfterOrderByDateAsc(Long categoryId, Instant now);
}
