package com.example.INAF.Security.Product.Api.Dto;

public record ProductRequestDto(
        String name,
        double price,
        int quantity
) {
}
