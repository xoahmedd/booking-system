package com.xopoirier.booking_system.event.internal.dtos;

import java.math.BigDecimal;
import java.time.Instant;

public record TicketTierDto(
    Long ticketTierId,
    Long eventId,
    String name,
    BigDecimal price,
    int capacity,
    Instant salesStartDate,
    Instant salesEndDate
) {}
