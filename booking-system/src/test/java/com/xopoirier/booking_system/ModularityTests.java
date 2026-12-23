package com.xopoirier.booking_system;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

class ModularityTests {
    @Test
    void verifiesModularStructure() {
        ApplicationModules.of(BookingSystemApplication.class).verify();
    }
}