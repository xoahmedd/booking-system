package com.xopoirier.booking_system.event.internal.dtos;

import java.time.Instant;
import java.util.List;

public record EventDto(
    Long eventId,
    Long categoryId,
    String categoryName,
    String name,
    String description,
    Instant date,
    String location,
    String coverImage,
    List<TicketTierDto> ticketTiers
) {}
