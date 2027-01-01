package com.xopoirier.booking_system.security.internal.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.xopoirier.booking_system.security.internal.dtos.AdminCreateUserRequest;
import com.xopoirier.booking_system.security.internal.dtos.RegisterResponse;
import com.xopoirier.booking_system.security.internal.services.AdminUserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class AdminUserController {

    private final AdminUserService adminUserService;

    public AdminUserController(AdminUserService adminUserService) {
        this.adminUserService = adminUserService;
    }

    @PostMapping
    public ResponseEntity<RegisterResponse> createUser(
            @Valid @RequestBody AdminCreateUserRequest request
    ) {
        RegisterResponse response = adminUserService.createUser(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}