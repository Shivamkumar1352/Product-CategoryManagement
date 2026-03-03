package com.example.Product.CategoryManagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
public class CategoryRequestDto {
    @NotBlank(message = "Name is mandatory" )
    @Size(min=3, message = "should be more than 2 length")
    private String categoryName;
    @NotBlank
    private String categoryDescription;
}
