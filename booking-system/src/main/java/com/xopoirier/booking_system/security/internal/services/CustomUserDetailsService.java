package com.xopoirier.booking_system.security.internal.services;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.xopoirier.booking_system.security.internal.CustomUserDetails;
import com.xopoirier.booking_system.user.api.UserInfo;
import com.xopoirier.booking_system.user.api.UserInfoService;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserInfoService userInfoService;

    public CustomUserDetailsService(UserInfoService userInfoService) {
        this.userInfoService = userInfoService;
    }

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        UserInfo user = userInfoService.findUserInfoByEmail(email);

        if (user == null) {
            throw new UsernameNotFoundException("User not found");
        }

        return new CustomUserDetails(user);
    }
}