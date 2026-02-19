package com.example.bestonlinestore.orderdetail.dtos;

import jakarta.validation.constraints.NotNull;

public record OrderDetailCreateRequest(

        @NotNull
        float price,

        @NotNull
        int quantity,

        @NotNull
        Long orderId
){}
