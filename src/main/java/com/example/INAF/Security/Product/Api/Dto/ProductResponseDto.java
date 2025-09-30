package com.example.INAF.Security.Product.Api.Dto;

public record ProductResponseDto(
        Integer idProduct,
        String name,
        double price,
        int quantity
) {
}
