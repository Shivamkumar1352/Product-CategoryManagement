package com.example.Product.CategoryManagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;
    @NotBlank(message = "product name cannot be empty")
    private String productName;
    @NotNull(message = "Price must not be null")
    @Positive(message = "Product price must be positive")
    private Double productPrice;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;
}
