package com.example.bestonlinestore.orders.dtos;

public record OrderResponse(
        Long id,
        int amount,
        String shippingAddres,
        Long userId

){}
