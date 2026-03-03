package com.example.bestonlinestore.products.dtos;

public record ProductPatchRequest(
        String name,
        Integer price,
        Integer weight,
        String category,
        Integer stock
){}
