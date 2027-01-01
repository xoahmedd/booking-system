package com.xopoirier.booking_system.security.internal.dtos;

public record LoginResponse(
    String accessToken,
    String tokenType
) {}