package com.xopoirier.booking_system.security.api;

public interface CurrentUserProvider {
    Long getCurrentUserId();
    boolean isCurrentUserAdmin();
}
