package com.xopoirier.booking_system.event.internal.controllers;

import java.time.Instant;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.xopoirier.booking_system.event.internal.dtos.EventDto;
import com.xopoirier.booking_system.event.internal.entities.Category;
import com.xopoirier.booking_system.event.internal.entities.Event;
import com.xopoirier.booking_system.event.internal.mappers.EventMapper;
import com.xopoirier.booking_system.event.internal.services.CategoryService;
import com.xopoirier.booking_system.event.internal.services.EventService;
import com.xopoirier.booking_system.shared.exceptions.BadRequestException;
import com.xopoirier.booking_system.shared.exceptions.NotFoundException;



@RestController
@RequestMapping("/events")
public class EventController {
    private final EventService eventService;
    private final CategoryService categoryService;
    private final EventMapper eventMapper;

    public EventController(EventService eventService, CategoryService categoryService, EventMapper eventMapper) {
        this.eventService = eventService;
        this.categoryService = categoryService;
        this.eventMapper = eventMapper;
    }

    @GetMapping()
    public ResponseEntity<List<EventDto>> getEventsInDetails(@RequestParam(required=false) Long category) {
        if (category == null){
            List<EventDto> events = eventService.getAll().stream()
                .map(eventMapper::toDetailDto)
                .toList();
            return ResponseEntity.ok(events);  
        }
        else{
            categoryService.getById(category)
                .orElseThrow(() -> new NotFoundException("The selected category does not exist."));
            List<EventDto> events = eventService.findByCategory(category, Instant.now()).stream()
                                    .map(eventMapper::toDetailDto)
                                    .toList();
            return ResponseEntity.ok(events);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventDto> getEventById(@PathVariable Long id) {
        EventDto event = eventMapper.toDetailDto(eventService.getById(id)
            .orElseThrow(() -> new NotFoundException("The event is unavailable or does not exist.")));
        return ResponseEntity.ok(event);
    }
    
    @PostMapping()
    public ResponseEntity<EventDto> createEvent(@RequestBody EventDto eventDto) {
        Category category = categoryService.getById(eventDto.categoryId())
            .orElseThrow(() -> new NotFoundException("Category not found with id: " + eventDto.categoryId()));
        Event event = eventMapper.toEvent(eventDto);
        event.setCategory(category);
        Event saved = eventService.save(event);
        return ResponseEntity.status(HttpStatus.CREATED).body(eventMapper.toDetailDto(saved));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<EventDto> updateEvent(@PathVariable Long id, @RequestBody EventDto eventDto) {
        Event existing = eventService.getById(id)
            .orElseThrow(() -> new NotFoundException("Event not found with id: " + id));
        eventMapper.updateEventFromDto(eventDto, existing);
        if (eventDto.categoryId() != null) {
            Category category = categoryService.getById(eventDto.categoryId())
                .orElseThrow(() -> new NotFoundException("Category not found with id: " + eventDto.categoryId()));
            existing.setCategory(category);
        }
        Event saved = eventService.save(existing);
        return ResponseEntity.ok(eventMapper.toDetailDto(saved));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id){
        eventService.getById(id).orElseThrow(() -> new NotFoundException("Event not found with id: " + id));
        eventService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/upcoming")
    public ResponseEntity<List<EventDto>> getEventByDate() {
        List<EventDto> events = eventService.findByDate(Instant.now()).stream()
                                .map(eventMapper::toDetailDto)
                                .toList();
        return ResponseEntity.ok(events);
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<EventDto>> getEventByName(@RequestParam String name) {
        if (name == null || name.isBlank()) {
            throw new BadRequestException("Enter an event name or keyword.");
        }
        List<EventDto> events = eventService.findByName(name.trim(), Instant.now()).stream()
                                .map(eventMapper::toDetailDto)
                                .toList();
        return ResponseEntity.ok(events);
    }

    
}
