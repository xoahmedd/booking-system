package com.xopoirier.booking_system.event.internal.services;

import java.time.Instant;
import java.util.List;

import org.springframework.stereotype.Service;

import com.xopoirier.booking_system.event.internal.entities.Event;
import com.xopoirier.booking_system.event.internal.repositories.EventRepository;
import com.xopoirier.booking_system.shared.BaseService;

@Service
public class EventService extends BaseService<Event, Long>{
    private final EventRepository eventRepository;
    public EventService(EventRepository eventRepository) {
        super(eventRepository);
        this.eventRepository=eventRepository;
    }

    public List<Event> findByDate(Instant now){
        return eventRepository.findByDateAfterOrderByDateAsc(now);
    }
    
    public List<Event> findByName(String name, Instant now){
        return eventRepository.findByNameContainingIgnoreCaseAndDateAfterOrderByDateAsc(name, now);
    }

    public List<Event> findByCategory(Long categoryId, Instant now){
        return eventRepository.findByCategory_CategoryIdAndDateAfterOrderByDateAsc(categoryId, now);
    }

}

