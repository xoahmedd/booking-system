package com.xopoirier.booking_system.event.internal.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.xopoirier.booking_system.event.internal.dtos.CategoryDto;
import com.xopoirier.booking_system.event.internal.entities.Category;
import com.xopoirier.booking_system.event.internal.mappers.EventMapper;
import com.xopoirier.booking_system.event.internal.services.CategoryService;
import com.xopoirier.booking_system.shared.exceptions.BadRequestException;
import com.xopoirier.booking_system.shared.exceptions.NotFoundException;

@RestController
@RequestMapping("/category")
public class CategoryController {
    private final CategoryService categoryService;
    private final EventMapper eventMapper;

    public CategoryController(CategoryService categoryService, EventMapper eventMapper) {
        this.categoryService = categoryService;
        this.eventMapper = eventMapper;
    }

    @GetMapping
    public ResponseEntity<List<CategoryDto>> getCategories() {
        List<CategoryDto> categories = categoryService.getAll().stream()
            .map(eventMapper::toCategoryDto)
            .toList();
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryDto> getCategoryById(@PathVariable Long id) {
        Category category = categoryService.getById(id)
            .orElseThrow(() -> new NotFoundException("Category not found with id: " + id));
        return ResponseEntity.ok(eventMapper.toCategoryDto(category));
    }

    @PostMapping
    public ResponseEntity<CategoryDto> createCategory(@RequestBody CategoryDto categoryDto) {
        validate(categoryDto);
        if (categoryService.nameTaken(categoryDto.name(), null)) {
            throw new BadRequestException("A category with this name already exists.");
        }
        Category category = eventMapper.toCategory(categoryDto);
        category.setName(categoryDto.name().trim());
        Category saved = categoryService.save(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(eventMapper.toCategoryDto(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryDto> updateCategory(@PathVariable Long id, @RequestBody CategoryDto categoryDto) {
        Category existing = categoryService.getById(id)
            .orElseThrow(() -> new NotFoundException("Category not found with id: " + id));
        validate(categoryDto);
        if (categoryService.nameTaken(categoryDto.name(), id)) {
            throw new BadRequestException("A category with this name already exists.");
        }
        eventMapper.updateCategoryFromDto(categoryDto, existing);
        existing.setName(categoryDto.name().trim());
        Category saved = categoryService.save(existing);
        return ResponseEntity.ok(eventMapper.toCategoryDto(saved));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        categoryService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private void validate(CategoryDto categoryDto) {
        if (categoryDto.name() == null || categoryDto.name().isBlank()) {
            throw new BadRequestException("Category name is required.");
        }
        if (categoryDto.name().trim().length() > 50) {
            throw new BadRequestException("Category name must be 50 characters or fewer.");
        }
    }
}
