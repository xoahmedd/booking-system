package com.xopoirier.booking_system.user.api;


public interface UserInfoService {

    UserInfo findUserInfoByEmail(String email);

    UserInfo createUser(CreateUserCommand command);

    void updatePasswordHash(Long userId, String passwordHash);

}
