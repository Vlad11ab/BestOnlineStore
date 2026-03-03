package com.example.bestonlinestore.orders.dtos;


public record OrderPatchRequest(
        Long userId,
        Integer amount,
        String shippingAddress

){}
