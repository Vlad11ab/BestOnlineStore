package com.example.bestonlinestore.orders.dtos;

import com.example.bestonlinestore.products.dtos.ProductResponse;
import com.example.bestonlinestore.users.dtos.UserResponse;

import java.io.Serializable;
import java.util.List;

public record OrderResponse(
        Long id,
        Integer amount,
        String shippingAddress,
        UserResponse user,
        List<ProductResponse> products
){}
