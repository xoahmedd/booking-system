package com.xopoirier.booking_system.event.internal.services;

import org.springframework.stereotype.Service;

import com.xopoirier.booking_system.event.internal.entities.Category;
import com.xopoirier.booking_system.event.internal.repositories.CategoryRepository;
import com.xopoirier.booking_system.shared.BaseService;

@Service
public class CategoryService extends BaseService<Category, Long>{
    
    public CategoryService(CategoryRepository categoryRepository) {
        super(categoryRepository);
    }
    
}
