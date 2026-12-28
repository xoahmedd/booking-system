package com.xopoirier.booking_system.user.internal.mappers;

import org.mapstruct.Mapper;

import com.xopoirier.booking_system.user.internal.dtos.UserDto;
import com.xopoirier.booking_system.user.internal.entities.User;

@Mapper(componentModel="spring")
public interface UserMapper {
    UserDto toUserDto(User user);
}
