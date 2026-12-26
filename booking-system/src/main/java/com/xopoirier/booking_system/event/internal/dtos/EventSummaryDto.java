package com.xopoirier.booking_system.event.internal.dtos;

import java.time.Instant;

public record EventSummaryDto(
    Long eventId,
    Long categoryId,
    String categoryName,
    String name,
    Instant date,
    String location,
    String coverImage
) {}
