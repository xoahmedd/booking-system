package com.xopoirier.booking_system.user.api;

public record UserInfo(
        Long id,
        String email,
        String passwordHash,
        UserRole role
) {}