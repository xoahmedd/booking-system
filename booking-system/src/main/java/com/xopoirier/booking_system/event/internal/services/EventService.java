package com.xopoirier.booking_system.event.internal.services;

import java.time.Instant;
import java.util.List;

import org.springframework.stereotype.Service;

import com.xopoirier.booking_system.event.internal.entities.Event;
import com.xopoirier.booking_system.event.internal.repositories.EventRepository;
import com.xopoirier.booking_system.shared.BaseService;
import com.xopoirier.booking_system.shared.exceptions.NotFoundException;

import jakarta.transaction.Transactional;

@Service
public class EventService extends BaseService<Event, Long>{
    private final EventRepository eventRepository;
    private final TicketTierService ticketTierService;

    public EventService(EventRepository eventRepository, TicketTierService ticketTierService) {
        super(eventRepository);
        this.eventRepository = eventRepository;
        this.ticketTierService = ticketTierService;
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

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!eventRepository.existsById(id)) {
            throw new NotFoundException("Event not found with id: " + id);
        }
        ticketTierService.deleteByEventId(id);
        super.deleteById(id);
    }

}

