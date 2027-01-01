package com.xopoirier.booking_system.security.internal.services;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.xopoirier.booking_system.security.internal.dtos.AdminCreateUserRequest;
import com.xopoirier.booking_system.security.internal.dtos.RegisterResponse;
import com.xopoirier.booking_system.user.api.CreateUserCommand;
import com.xopoirier.booking_system.user.api.UserInfo;
import com.xopoirier.booking_system.user.api.UserInfoService;

@Service
public class AdminUserService {

    private final UserInfoService userInfoService;
    private final PasswordEncoder passwordEncoder;

    public AdminUserService(
            UserInfoService userInfoService,
            PasswordEncoder passwordEncoder
    ) {
        this.userInfoService = userInfoService;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public RegisterResponse createUser(AdminCreateUserRequest request) {

        String passwordHash = passwordEncoder.encode(request.password());

        CreateUserCommand command = new CreateUserCommand(
                request.firstName(),
                request.lastName(),
                request.username(),
                request.email(),
                passwordHash,
                request.phoneNumber(),
                request.role()
        );

        UserInfo user = userInfoService.createUser(command);

        return new RegisterResponse(
                user.id(),
                user.email(),
                user.role()
        );
    }
}