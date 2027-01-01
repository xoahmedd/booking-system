package com.xopoirier.booking_system.security.internal.services;

import java.time.Instant;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.oauth2.jwt.Jwt;

import com.xopoirier.booking_system.security.internal.repositories.RevokedTokenRepository;
import com.xopoirier.booking_system.security.internal.entities.RevokedToken;



@Service
public class RevokedTokenService {

    private final RevokedTokenRepository revokedTokenRepository;

    public RevokedTokenService(RevokedTokenRepository revokedTokenRepository) {
        this.revokedTokenRepository = revokedTokenRepository;
    }

    @Transactional
    public void revokeToken(Jwt jwt) {

        String jti = jwt.getId();

        if (jti == null || jti.isBlank()) {
            throw new IllegalArgumentException("JWT ID is missing");
        }

        if (revokedTokenRepository.existsByJti(jti)) {
            return;
        }

        RevokedToken revokedToken = new RevokedToken();

        revokedToken.setJti(jti);
        revokedToken.setExpiresAt(jwt.getExpiresAt());
        revokedToken.setRevokedAt(Instant.now());

        revokedTokenRepository.save(revokedToken);
    }

    @Transactional(readOnly = true)
    public boolean isTokenRevoked(String jti) {
        return revokedTokenRepository.existsByJti(jti);
    }
}
