package com.example.Product.CategoryManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ApiResponse<T>{
    Long status;
    String message;
    T data;
}
