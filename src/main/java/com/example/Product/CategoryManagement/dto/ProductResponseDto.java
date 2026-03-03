package com.example.Product.CategoryManagement.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Builder
public class ProductResponseDto {
    private Long id;
    private String productName;
    private Double productPrice;
    private Long categoryId;
    private String categoryName;
}
