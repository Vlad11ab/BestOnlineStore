package com.example.bestonlinestore.products.dtos;


public record ProductResponse(
        Long id,
        String name,
        Integer price,
        Integer weight,
        String category,
        Integer stock
){}
