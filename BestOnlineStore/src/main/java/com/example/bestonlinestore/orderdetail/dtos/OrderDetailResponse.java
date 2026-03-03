package com.example.bestonlinestore.orderdetail.dtos;

public record OrderDetailResponse(
        Long id,
        float price,
        Integer quantity
){}
