package com.xopoirier.booking_system.user.internal.repositories;

import com.xopoirier.booking_system.shared.BaseRepo;
import com.xopoirier.booking_system.user.internal.entities.User;

public interface UserRepository extends BaseRepo<User, Long>{
    User findByEmail(String email);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
}
