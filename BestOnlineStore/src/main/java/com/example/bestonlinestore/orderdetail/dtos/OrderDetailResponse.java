package com.example.bestonlinestore.orderdetail.dtos;

public record OrderDetailResponse(
        Long id,
        Double price,
        Integer quantity
){}
