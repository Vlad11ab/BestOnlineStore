package com.example.bestonlinestore.products.dtos;

public record ProductPatchRequest(
        String name,
        int price,
        int weight,
        String category,
        int stock
){}
