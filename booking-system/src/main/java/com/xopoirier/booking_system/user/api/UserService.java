package com.xopoirier.booking_system.user.api;

import java.util.Optional;

public interface UserService {

    Optional<UserInfo> findUserById(Long userId);

}