package com.example.Product.CategoryManagement.controller;

import com.example.Product.CategoryManagement.dto.ApiResponse;
import com.example.Product.CategoryManagement.dto.ProductRequestDto;
import com.example.Product.CategoryManagement.dto.ProductResponseDto;
import com.example.Product.CategoryManagement.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponseDto>> addProduct(
            @Valid @RequestBody ProductRequestDto product) {

        ProductResponseDto data = productService.createProduct(product);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        201L,
                        "Product created successfully",
                        data
                ));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductResponseDto>>> getAllProducts() {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        200L,
                        "Products fetched successfully",
                        productService.getAllProducts()
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponseDto>> getProductById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        200L,
                        "Product fetched successfully",
                        productService.getProductById(id)
                )
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponseDto>> updateProductById(
            @PathVariable Long id,
            @RequestBody ProductRequestDto product) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        200L,
                        "Product updated successfully",
                        productService.updateProduct(id, product)
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProductById(
            @PathVariable Long id) {

        productService.deleteProduct(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body(new ApiResponse<>(
                        204L,
                        "Product deleted successfully",
                        null
                ));
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<ApiResponse<List<ProductResponseDto>>> getProductsByCategoryId(
            @PathVariable Long categoryId) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        200L,
                        "Products fetched successfully for category",
                        productService.getProductsByCategory(categoryId)
                )
        );
    }
}