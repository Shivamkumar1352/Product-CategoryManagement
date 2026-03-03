package com.example.Product.CategoryManagement.controller;

import com.example.Product.CategoryManagement.dto.ApiResponse;
import com.example.Product.CategoryManagement.dto.CategoryRequestDto;
import com.example.Product.CategoryManagement.dto.CategoryResponseDto;
import com.example.Product.CategoryManagement.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CategoryResponseDto>> addCategory(
            @Valid @RequestBody CategoryRequestDto category) {

        CategoryResponseDto data = categoryService.createCategory(category);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        201L,
                        "Category created successfully",
                        data
                ));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CategoryResponseDto>>> getAllCategories() {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        200L,
                        "Categories fetched successfully",
                        categoryService.getAllCategories()
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryResponseDto>> getCategoryById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        200L,
                        "Category fetched successfully",
                        categoryService.getCategoryById(id)
                )
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryResponseDto>> updateCategory(
            @PathVariable Long id,
            @RequestBody CategoryRequestDto category) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        200L,
                        "Category updated successfully",
                        categoryService.updateCategory(id, category)
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCategoryById(
            @PathVariable Long id) {

        categoryService.deleteCategory(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body(new ApiResponse<>(
                        204L,
                        "Category deleted successfully",
                        null
                ));
    }
}