package com.example.bestonlinestore.products.dtos;


public record ProductResponse(
        Long id,
        String name,
        int price,
        int weight,
        String category,
        int stock
){}
