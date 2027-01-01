package com.xopoirier.booking_system.user.internal.services;

import java.time.Instant;

import org.springframework.stereotype.Service;

import com.xopoirier.booking_system.shared.exceptions.BadRequestException;
import com.xopoirier.booking_system.shared.exceptions.NotFoundException;
import com.xopoirier.booking_system.user.api.CreateUserCommand;
import com.xopoirier.booking_system.user.api.UserInfo;
import com.xopoirier.booking_system.user.api.UserInfoService;
import com.xopoirier.booking_system.user.internal.entities.User;
import com.xopoirier.booking_system.user.internal.repositories.UserRepository;

@Service
public class UserInfoServiceImpl implements UserInfoService {

    private final UserRepository userRepository;

    public UserInfoServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserInfo findUserInfoByEmail(String email) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            return null;
        }

        return new UserInfo(
            user.getUserID(),
            user.getEmail(),
            user.getPasswordHash(),
            user.getRole()
        );
    }

    @Override
    public UserInfo createUser(CreateUserCommand command) {

        // Validate role
        if (command.role() == null) {
            throw new BadRequestException("User role is required");
        }

        // Check duplicate email
        if (userRepository.existsByEmail(command.email())) {
            throw new BadRequestException("Email is already registered");
        }

        // Check duplicate username
        if (userRepository.existsByUsername(command.username())) {
            throw new BadRequestException("Username is already taken");
        }

        User user = new User();

        user.setFirstName(command.firstName());
        user.setLastName(command.lastName());
        user.setUsername(command.username());
        user.setEmail(command.email());
        user.setPasswordHash(command.passwordHash());
        user.setPhoneNumber(command.phoneNumber());
        user.setRole(command.role());

        Instant now = Instant.now();
        user.setCreatedAt(now);
        user.setUpdatedAt(now);

        User savedUser = userRepository.save(user);

        return new UserInfo(
            savedUser.getUserID(),
            savedUser.getEmail(),
            savedUser.getPasswordHash(),
            savedUser.getRole()
        );
    }
    
    @Override
    public void updatePasswordHash(Long userId, String passwordHash) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new NotFoundException("User not found")
                );

        user.setPasswordHash(passwordHash);
        user.setUpdatedAt(Instant.now());

        userRepository.save(user);
    }
}