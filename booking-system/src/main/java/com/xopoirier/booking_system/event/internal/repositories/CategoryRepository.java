package com.xopoirier.booking_system.event.internal.repositories;

import java.util.Optional;

import com.xopoirier.booking_system.event.internal.entities.Category;
import com.xopoirier.booking_system.shared.BaseRepo;

public interface CategoryRepository extends BaseRepo<Category, Long>{

    Optional<Category> findByNameIgnoreCase(String name);
}
