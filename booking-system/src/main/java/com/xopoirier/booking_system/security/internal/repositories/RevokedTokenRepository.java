package com.xopoirier.booking_system.security.internal.repositories;

import java.time.Instant;

import com.xopoirier.booking_system.security.internal.entities.RevokedToken;
import com.xopoirier.booking_system.shared.BaseRepo;



public interface RevokedTokenRepository extends BaseRepo<RevokedToken, String> {

    boolean existsByJti(String jti);

    long deleteByExpiresAtBefore(Instant instant);
}
