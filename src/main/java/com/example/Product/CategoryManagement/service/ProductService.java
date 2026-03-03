package com.example.Product.CategoryManagement.service;

import com.example.Product.CategoryManagement.dto.ProductRequestDto;
import com.example.Product.CategoryManagement.dto.ProductResponseDto;
import com.example.Product.CategoryManagement.entity.Product;

import java.util.List;

public interface ProductService {
    // Create product and assign to category
    ProductResponseDto createProduct(ProductRequestDto product);

    // Get all products
    List<ProductResponseDto> getAllProducts();

    // Get product by ID
    ProductResponseDto getProductById(Long productId);

    // Update product
    ProductResponseDto updateProduct(Long productId, ProductRequestDto product);

    // Delete product
    void deleteProduct(Long productId);

    // Get products by category
    List<ProductResponseDto> getProductsByCategory(Long categoryId);
}
