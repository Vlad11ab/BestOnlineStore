package com.example.bestonlinestore.orderdetail.dtos;

public record OrderDetailPatchRequest(
        float price,
        Integer quantity,
        Long orderId

){}
