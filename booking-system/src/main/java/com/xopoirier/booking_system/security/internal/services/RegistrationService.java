package com.xopoirier.booking_system.security.internal.services;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.xopoirier.booking_system.security.internal.dtos.RegisterRequest;
import com.xopoirier.booking_system.user.api.CreateUserCommand;
import com.xopoirier.booking_system.user.api.UserInfo;
import com.xopoirier.booking_system.user.api.UserInfoService;
import com.xopoirier.booking_system.user.api.UserRole;

@Service
public class RegistrationService {

    private final UserInfoService userInfoService;
    private final PasswordEncoder passwordEncoder;

    public RegistrationService(
            UserInfoService userInfoService,
            PasswordEncoder passwordEncoder
    ) {
        this.userInfoService = userInfoService;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserInfo register(RegisterRequest request) {

        String passwordHash = passwordEncoder.encode(request.password());

        CreateUserCommand command = new CreateUserCommand(
                request.firstName(),
                request.lastName(),
                request.username(),
                request.email(),
                passwordHash,
                request.phoneNumber(),
                UserRole.CUSTOMER
        );

        return userInfoService.createUser(command);
    }
}