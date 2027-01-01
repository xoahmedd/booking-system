package com.xopoirier.booking_system.user.api;

public record CreateUserCommand(
        String firstName,
        String lastName,
        String username,
        String email,
        String passwordHash,
        String phoneNumber,
        UserRole role
) {}