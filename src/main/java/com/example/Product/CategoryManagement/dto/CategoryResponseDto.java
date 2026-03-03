package com.example.Product.CategoryManagement.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@Builder
@ToString
public class CategoryResponseDto {
    private Long id;
    private String categoryName;
    private String categoryDescription;
    private List<String> products;

}
