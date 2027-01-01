package com.xopoirier.booking_system.security.internal.services;

import java.nio.charset.StandardCharsets;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.xopoirier.booking_system.security.internal.dtos.ChangePasswordRequest;
import com.xopoirier.booking_system.user.api.UserInfo;
import com.xopoirier.booking_system.user.api.UserInfoService;

@Service
public class ChangePasswordService {

    private final UserInfoService userInfoService;
    private final PasswordEncoder passwordEncoder;

    public ChangePasswordService(
            UserInfoService userInfoService,
            PasswordEncoder passwordEncoder
    ) {
        this.userInfoService = userInfoService;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void changePassword(
            Authentication authentication,
            ChangePasswordRequest request
    ) {

        if (!(authentication instanceof JwtAuthenticationToken jwtAuthentication)) {
            throw new BadCredentialsException("Invalid authentication");
        }

        Long userId = jwtAuthentication.getToken()
                .getClaim("userId");

        if (userId == null) {
            throw new BadCredentialsException("Invalid authentication");
        }

        String email = authentication.getName();

        UserInfo user = userInfoService.findUserInfoByEmail(email);

        if (user == null || !user.id().equals(userId)) {
            throw new BadCredentialsException("Invalid authentication");
        }

        if (!passwordEncoder.matches(
                request.currentPassword(),
                user.passwordHash()
        )) {
            throw new BadCredentialsException("Current password is incorrect");
        }

        if (request.newPassword().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new IllegalArgumentException(
                    "New password must not exceed 72 bytes"
            );
        }

        if (passwordEncoder.matches(
                request.newPassword(),
                user.passwordHash()
        )) {
            throw new IllegalArgumentException(
                    "New password must be different from current password"
            );
        }

        String newPasswordHash = passwordEncoder.encode(request.newPassword());

        userInfoService.updatePasswordHash(userId, newPasswordHash);
    }
}
