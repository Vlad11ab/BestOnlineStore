package com.example.bestonlinestore.orderdetail.dtos;

public record OrderDetailResponse(
        Long id,
        float price,
        int quantity,
        Long orderId

){}
