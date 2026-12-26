package com.xopoirier.booking_system.event.internal.controllers;

import java.math.BigDecimal;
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

import com.xopoirier.booking_system.event.internal.dtos.TicketTierDto;
import com.xopoirier.booking_system.event.internal.entities.Event;
import com.xopoirier.booking_system.event.internal.entities.TicketTier;
import com.xopoirier.booking_system.event.internal.mappers.EventMapper;
import com.xopoirier.booking_system.event.internal.services.EventService;
import com.xopoirier.booking_system.event.internal.services.TicketTierService;
import com.xopoirier.booking_system.shared.exceptions.BadRequestException;
import com.xopoirier.booking_system.shared.exceptions.NotFoundException;

@RestController
@RequestMapping("/ticket_tier")
public class TicketTierController {
    private final TicketTierService ticketTierService;
    private final EventService eventService;
    private final EventMapper eventMapper;

    public TicketTierController(TicketTierService ticketTierService, EventService eventService, EventMapper eventMapper) {
        this.ticketTierService = ticketTierService;
        this.eventService = eventService;
        this.eventMapper = eventMapper;
    }

    @GetMapping
    public ResponseEntity<List<TicketTierDto>> getTicketTiers(@RequestParam(required = false) Long eventId) {
        if (eventId != null) {
            requireEvent(eventId);
        }
        List<TicketTier> tiers = eventId == null
            ? ticketTierService.getAll()
            : ticketTierService.findByEventId(eventId);
        List<TicketTierDto> response = tiers.stream()
            .map(eventMapper::toTicketTierDto)
            .toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TicketTierDto> getTicketTierById(@PathVariable Long id) {
        TicketTier tier = ticketTierService.getById(id)
            .orElseThrow(() -> new NotFoundException("Ticket tier not found with id: " + id));
        return ResponseEntity.ok(eventMapper.toTicketTierDto(tier));
    }

    @PostMapping
    public ResponseEntity<TicketTierDto> createTicketTier(@RequestBody TicketTierDto ticketTierDto) {
        validate(ticketTierDto, true);
        Event event = requireEvent(ticketTierDto.eventId());
        TicketTier tier = eventMapper.toTicketTier(ticketTierDto);
        tier.setName(ticketTierDto.name().trim());
        tier.setEvent(event);
        TicketTier saved = ticketTierService.save(tier);
        return ResponseEntity.status(HttpStatus.CREATED).body(eventMapper.toTicketTierDto(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TicketTierDto> updateTicketTier(@PathVariable Long id, @RequestBody TicketTierDto ticketTierDto) {
        TicketTier existing = ticketTierService.getById(id)
            .orElseThrow(() -> new NotFoundException("Ticket tier not found with id: " + id));
        validate(ticketTierDto, false);
        eventMapper.updateTicketTierFromDto(ticketTierDto, existing);
        existing.setName(ticketTierDto.name().trim());
        if (ticketTierDto.eventId() != null) {
            existing.setEvent(requireEvent(ticketTierDto.eventId()));
        }
        TicketTier saved = ticketTierService.save(existing);
        return ResponseEntity.ok(eventMapper.toTicketTierDto(saved));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicketTier(@PathVariable Long id) {
        ticketTierService.getById(id)
            .orElseThrow(() -> new NotFoundException("Ticket tier not found with id: " + id));
        ticketTierService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private Event requireEvent(Long eventId) {
        return eventService.getById(eventId)
            .orElseThrow(() -> new NotFoundException("Event not found with id: " + eventId));
    }

    private void validate(TicketTierDto ticketTierDto, boolean creating) {
        if (creating && ticketTierDto.eventId() == null) {
            throw new BadRequestException("Event id is required.");
        }
        if (ticketTierDto.name() == null || ticketTierDto.name().isBlank()) {
            throw new BadRequestException("Ticket tier name is required.");
        }
        if (ticketTierDto.name().trim().length() > 50) {
            throw new BadRequestException("Ticket tier name must be 50 characters or fewer.");
        }
        if (ticketTierDto.price() == null || ticketTierDto.price().compareTo(BigDecimal.ZERO) < 0) {
            throw new BadRequestException("Ticket tier price must be zero or greater.");
        }
        if (ticketTierDto.capacity() < 0) {
            throw new BadRequestException("Ticket tier capacity must be zero or greater.");
        }
        if (ticketTierDto.salesStartDate() != null
                && ticketTierDto.salesEndDate() != null
                && !ticketTierDto.salesEndDate().isAfter(ticketTierDto.salesStartDate())) {
            throw new BadRequestException("Sales end date must be after the sales start date.");
        }
    }
}
