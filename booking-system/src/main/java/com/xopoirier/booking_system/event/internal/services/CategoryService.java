package com.xopoirier.booking_system.event.internal.services;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.xopoirier.booking_system.event.internal.entities.Category;
import com.xopoirier.booking_system.event.internal.repositories.CategoryRepository;
import com.xopoirier.booking_system.shared.BaseService;
import com.xopoirier.booking_system.shared.exceptions.BadRequestException;
import com.xopoirier.booking_system.shared.exceptions.NotFoundException;

import jakarta.transaction.Transactional;

@Service
public class CategoryService extends BaseService<Category, Long>{
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        super(categoryRepository);
        this.categoryRepository = categoryRepository;
    }

    public boolean nameTaken(String name, Long excludingId) {
        Optional<Category> existing = categoryRepository.findByNameIgnoreCase(name);
        return existing.isPresent() && !existing.get().getCategoryId().equals(excludingId);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Category category = categoryRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Category not found with id: " + id));
        if (!category.getEvents().isEmpty()) {
            throw new BadRequestException("This category cannot be deleted because events are still assigned to it.");
        }
        super.deleteById(id);
    }
}
