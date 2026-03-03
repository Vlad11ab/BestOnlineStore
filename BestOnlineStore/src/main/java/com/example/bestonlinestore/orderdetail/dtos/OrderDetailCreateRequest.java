package com.example.bestonlinestore.orderdetail.dtos;

import jakarta.validation.constraints.NotNull;

public record OrderDetailCreateRequest(

        @NotNull
        float price,

        @NotNull
        Integer quantity,

        @NotNull
        Long orderId
){}
