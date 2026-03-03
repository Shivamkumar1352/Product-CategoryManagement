package com.example.Product.CategoryManagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductRequestDto {
    @NotBlank
    @Size(min = 3, message = "product name should be greater than 2")
    private String productName;
    @NotNull
    @Positive
    private Double productPrice;
    @NotNull
    private Long categoryId;
}
