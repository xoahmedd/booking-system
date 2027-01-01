package com.xopoirier.booking_system.security.internal.dtos;

import com.xopoirier.booking_system.user.api.UserRole;

public record RegisterResponse(
        Long id,
        String email,
        UserRole role
) {}