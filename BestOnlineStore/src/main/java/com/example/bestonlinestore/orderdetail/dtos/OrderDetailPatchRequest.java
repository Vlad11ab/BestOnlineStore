package com.example.bestonlinestore.orderdetail.dtos;

public record OrderDetailPatchRequest(
        float price,
        int quantity,
        Long orderId

){}
