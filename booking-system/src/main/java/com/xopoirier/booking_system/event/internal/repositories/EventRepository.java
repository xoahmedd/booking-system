package com.xopoirier.booking_system.event.internal.repositories;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;

import com.xopoirier.booking_system.event.internal.entities.Event;
import com.xopoirier.booking_system.shared.BaseRepo;

public interface EventRepository extends BaseRepo<Event, Long>{

    @Override
    @EntityGraph(attributePaths = {"category", "ticketTiers"})
    List<Event> findAll();

    @EntityGraph(attributePaths = {"category", "ticketTiers"})
    List<Event> findByDateAfterOrderByDateAsc(Instant now);

    @EntityGraph(attributePaths = {"category", "ticketTiers"})
    List<Event> findByNameContainingIgnoreCaseAndDateAfterOrderByDateAsc(String name, Instant now);

    @EntityGraph(attributePaths = {"category", "ticketTiers"})
    List<Event> findByCategory_CategoryIdAndDateAfterOrderByDateAsc(Long categoryId, Instant now);

    Optional<Event> findByTicketTiers_TicketTierId(Long ticketTierId);
}
