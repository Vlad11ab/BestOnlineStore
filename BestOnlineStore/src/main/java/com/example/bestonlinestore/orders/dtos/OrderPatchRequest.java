package com.example.bestonlinestore.orders.dtos;


public record OrderPatchRequest(
        Long userId,
        int amount,
        String shippingAddres

){}
