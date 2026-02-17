package com.example.bestonlinestore.products.dtos;

public record ProductUpdateRequest(
        String name,
        int price,
        int weight,
        String category,
        int stock
){}
