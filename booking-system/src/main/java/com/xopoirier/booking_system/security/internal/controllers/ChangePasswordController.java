package com.xopoirier.booking_system.security.internal.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.xopoirier.booking_system.security.internal.dtos.ChangePasswordRequest;
import com.xopoirier.booking_system.security.internal.services.ChangePasswordService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class ChangePasswordController {

    private final ChangePasswordService changePasswordService;

    public ChangePasswordController(
            ChangePasswordService changePasswordService
    ) {
        this.changePasswordService = changePasswordService;
    }

    @PostMapping("/change-password")
    public ResponseEntity<Void> changePassword(
            Authentication authentication,
            @Valid @RequestBody ChangePasswordRequest request
    ) {

        changePasswordService.changePassword(authentication, request);

        return ResponseEntity.noContent().build();
    }
}
