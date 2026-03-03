package com.example.Product.CategoryManagement.service.impl;

import com.example.Product.CategoryManagement.dto.ProductRequestDto;
import com.example.Product.CategoryManagement.dto.ProductResponseDto;
import com.example.Product.CategoryManagement.entity.Category;
import com.example.Product.CategoryManagement.entity.Product;
import com.example.Product.CategoryManagement.exception.CategoryNotFoundException;
import com.example.Product.CategoryManagement.exception.InvalidProductDataException;
import com.example.Product.CategoryManagement.exception.ProductNotFoundException;
import com.example.Product.CategoryManagement.repository.CategoryRepository;
import com.example.Product.CategoryManagement.repository.ProductRepository;
import com.example.Product.CategoryManagement.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductServiceImpl(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public ProductResponseDto createProduct(ProductRequestDto product) {

        if (product.getProductPrice() != null && product.getProductPrice() <= 0) {
            throw new InvalidProductDataException("Product price must be greater than zero");
        }

        Category category= categoryRepository.findById(product.getCategoryId()).orElseThrow(
                ()-> new CategoryNotFoundException("Category not found with id " + product.getCategoryId())
        );
        Product productEntity = new Product();
        productEntity.setCategory(category);
        productEntity.setProductName(product.getProductName());
        productEntity.setProductPrice(product.getProductPrice());

        Product saved = productRepository.save(productEntity);

        return ProductResponseDto.builder()
                .id(saved.getProductId())
                .productName(saved.getProductName())
                .productPrice(saved.getProductPrice())
                .categoryId(category.getCategoryId())
                .categoryName(category.getCategoryName())
                .build();
    }

    @Override
    public List<ProductResponseDto> getAllProducts() {
        List<Product> products = productRepository.findAll();
        return products.stream()
                .map(product -> ProductResponseDto
                        .builder()
                        .id(product.getProductId())
                        .productName(product.getProductName())
                        .productPrice(product.getProductPrice())
                        .categoryId(product.getCategory().getCategoryId())
                        .categoryName(product.getCategory().getCategoryName())
                        .build())
                        .toList()
                ;
    }

    @Override
    public ProductResponseDto getProductById(Long productId) {
        Optional<Product> optionalProduct = productRepository.findById(productId);
        if(optionalProduct.isPresent()){
            Product product = optionalProduct.get();
            return ProductResponseDto.builder().id(product.getProductId()).productName(product.getProductName()).productPrice(product.getProductPrice()).categoryId(product.getCategory().getCategoryId()).categoryName(product.getCategory().getCategoryName()).build();
        }else {
            throw new ProductNotFoundException("Product not found with id " + productId);
        }
    }

    @Override
    public ProductResponseDto updateProduct(Long productId, ProductRequestDto product) {
            Product productEntity = productRepository.findById(productId).orElseThrow(
                    ()-> new ProductNotFoundException("Product not found with id " + productId)
            );
            if(product.getProductName()!=null){
                productEntity.setProductName(product.getProductName());
            }
            if(product.getProductPrice()!=null){
                productEntity.setProductPrice(product.getProductPrice());
            }
            if(product.getCategoryId()!=null){
                Category category = categoryRepository.findById(product.getCategoryId())
                        .orElseThrow(() ->
                                new CategoryNotFoundException(
                                        "Category not found with id " + product.getCategoryId()));
                productEntity.setCategory(category);
            }
            Product save = productRepository.save(productEntity);
            return ProductResponseDto.builder()
                    .id(save.getProductId())
                    .productName(save.getProductName())
                    .productPrice(save.getProductPrice())
                    .categoryId(save.getCategory().getCategoryId())
                    .categoryName(save.getCategory().getCategoryName())
                    .build();
    }

    @Override
    public void deleteProduct(Long productId) {
        if(productRepository.existsById(productId)){
            productRepository.deleteById(productId);
        }else{
            throw new ProductNotFoundException("Product not found with id " + productId);
        }
    }

    @Override
    public List<ProductResponseDto> getProductsByCategory(Long categoryId) {
        List<Product> products =  productRepository.findByCategory_CategoryId(categoryId);
        return products.stream()
                .map(
                        product -> ProductResponseDto
                                .builder()
                                .id(product.getProductId())
                                .productName(product.getProductName())
                                .productPrice(product.getProductPrice())
                                .categoryId(product.getCategory().getCategoryId())
                                .categoryName(product.getCategory().getCategoryName())
                                .build()
                ).toList();
    }
}
