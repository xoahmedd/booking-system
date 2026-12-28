package com.xopoirier.booking_system.user.internal.services;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.xopoirier.booking_system.user.api.UserInfo;
import com.xopoirier.booking_system.user.api.UserService;
import com.xopoirier.booking_system.user.internal.repositories.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Optional<UserInfo> findUserById(Long userId) {
        return userRepository.findById(userId)
                .map(user -> new UserInfo(
                        user.getUserID(),
                        user.getEmail(),
                        user.getFirstName()
                ));
    }
}