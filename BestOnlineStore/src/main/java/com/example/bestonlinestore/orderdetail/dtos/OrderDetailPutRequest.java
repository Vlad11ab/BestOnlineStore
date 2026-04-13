package com.example.bestonlinestore.orderdetail.dtos;

import jakarta.validation.constraints.NotNull;

public record OrderDetailPutRequest(
        @NotNull
        Double price,
        @NotNull
        Integer quantity,
        @NotNull
        Long orderId
){}
