package com.xopoirier.booking_system.user.internal.dtos;

public record UserDto(
    Long userID,
    String firstName,
    String lastName,
    String username,
    String email
) {}
