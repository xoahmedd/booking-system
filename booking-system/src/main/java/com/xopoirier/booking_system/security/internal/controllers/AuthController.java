package com.xopoirier.booking_system.security.internal.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.xopoirier.booking_system.security.internal.dtos.LoginRequest;
import com.xopoirier.booking_system.security.internal.dtos.LoginResponse;
import com.xopoirier.booking_system.security.internal.dtos.RegisterRequest;
import com.xopoirier.booking_system.security.internal.dtos.RegisterResponse;
import com.xopoirier.booking_system.security.internal.services.AuthenticationService;
import com.xopoirier.booking_system.security.internal.services.RegistrationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationService authenticationService;
    private final RegistrationService registrationService;

    public AuthController(
            AuthenticationService authenticationService,
            RegistrationService registrationService
    ) {
        this.authenticationService = authenticationService;
        this.registrationService = registrationService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request
    ) {
        return ResponseEntity.ok(
                authenticationService.login(request)
        );
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(
            @Valid @RequestBody RegisterRequest request
    ) {
        var user = registrationService.register(request);

        RegisterResponse response = new RegisterResponse(
                user.id(),
                user.email(),
                user.role()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}