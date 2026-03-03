package com.example.Product.CategoryManagement.service;

import com.example.Product.CategoryManagement.dto.CategoryRequestDto;
import com.example.Product.CategoryManagement.dto.CategoryResponseDto;
import com.example.Product.CategoryManagement.entity.Category;

import java.util.List;

public interface CategoryService {
    // Create a new category
    CategoryResponseDto createCategory(CategoryRequestDto category);

    // Get all categories
    List<CategoryResponseDto> getAllCategories();

    // Get category by ID
    CategoryResponseDto getCategoryById(Long categoryId);

    // Update category
    CategoryResponseDto updateCategory(Long categoryId, CategoryRequestDto category);

    // Delete category
    void deleteCategory(Long categoryId);
}
