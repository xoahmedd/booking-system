package com.xopoirier.booking_system.event.internal.dtos;

public record CategoryDto(
    Long categoryId,
    String name,
    String description
) {}
