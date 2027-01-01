package com.xopoirier.booking_system.security.internal.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.xopoirier.booking_system.security.internal.services.RevokedTokenService;

@RestController
@RequestMapping("/api/auth")
public class LogoutController {

    private final RevokedTokenService revokedTokenService;

    public LogoutController(RevokedTokenService revokedTokenService) {
        this.revokedTokenService = revokedTokenService;
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(Authentication authentication) {

        if (!(authentication instanceof JwtAuthenticationToken jwtAuthentication)) {
            return ResponseEntity.status(401).build();
        }

        revokedTokenService.revokeToken(jwtAuthentication.getToken());

        return ResponseEntity.noContent().build();
    }
}
