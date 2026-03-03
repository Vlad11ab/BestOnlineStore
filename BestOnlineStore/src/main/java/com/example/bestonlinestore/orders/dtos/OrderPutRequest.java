package com.example.bestonlinestore.orders.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record OrderPutRequest(
        @NotNull
        Long userId,
        @NotNull
        Integer amount,
        @NotBlank
        String shippingAddress
){}
