package com.example.bestonlinestore.orderdetail.dtos;

public record OrderDetailPatchRequest(
        Double price,
        Integer quantity,
        Long orderId
){}
