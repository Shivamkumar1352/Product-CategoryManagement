package com.example.Product.CategoryManagement.service.impl;

import com.example.Product.CategoryManagement.dto.CategoryRequestDto;
import com.example.Product.CategoryManagement.dto.CategoryResponseDto;
import com.example.Product.CategoryManagement.entity.Category;
import com.example.Product.CategoryManagement.entity.Product;
import com.example.Product.CategoryManagement.exception.CategoryNotFoundException;
import com.example.Product.CategoryManagement.repository.CategoryRepository;
import com.example.Product.CategoryManagement.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public CategoryResponseDto createCategory(CategoryRequestDto category) {
        Category categoryEntity = new Category();
        categoryEntity.setCategoryName(category.getCategoryName());
        categoryEntity.setCategoryDescription(category.getCategoryDescription());
        Category save =  categoryRepository.save(categoryEntity);
        return CategoryResponseDto.builder()
                .id(save.getCategoryId())
                .categoryName(save.getCategoryName())
                .categoryDescription(save.getCategoryDescription())
                .products(save.getProductList().stream().map(Product::getProductName).toList())
                .build();
    }

    @Override
    public List<CategoryResponseDto> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();

        return categories.stream().map(category -> CategoryResponseDto.builder().id(category.getCategoryId())
                .categoryName(category.getCategoryName())
                .categoryDescription(category.getCategoryDescription())
                .products(category.getProductList().stream().map(Product::getProductName).toList())
                .build()).toList();
    }

    @Override
    public CategoryResponseDto getCategoryById(Long categoryId) {
        Optional<Category> category = categoryRepository.findById(categoryId);
        if(category.isPresent()){
            Category categoryEntity = category.get();
            return CategoryResponseDto.builder()
                    .id(categoryId)
                    .categoryName(categoryEntity.getCategoryName())
                    .categoryDescription(categoryEntity.getCategoryDescription())
                    .products(categoryEntity.getProductList().stream().map(Product::getProductName).toList())
                    .build();
        }else {
            throw new CategoryNotFoundException("Category not found with id " + categoryId);
        }
    }

    @Override
    public CategoryResponseDto updateCategory(Long categoryId, CategoryRequestDto category) {
        Category categoryEntity = categoryRepository.findById(categoryId).orElseThrow(
                () -> new CategoryNotFoundException("Category not found with id " + categoryId)
        );
            if(category.getCategoryName()!=null){
                categoryEntity.setCategoryName(category.getCategoryName());
            }
            if(category.getCategoryDescription()!=null){
                categoryEntity.setCategoryDescription(category.getCategoryDescription());
            }
            Category save = categoryRepository.save(categoryEntity);
            return CategoryResponseDto.builder()
                    .id(save.getCategoryId())
                    .categoryName(save.getCategoryName())
                    .categoryDescription(save.getCategoryDescription())
                    .products(save.getProductList().stream().map(Product::getProductName).toList())
                    .build();
    }

    @Override
    public void deleteCategory(Long categoryId) {
        if(categoryRepository.existsById(categoryId)){
            categoryRepository.deleteById(categoryId);
        }else{
            throw new CategoryNotFoundException("Category not found with id " + categoryId);
        }
    }
}
