package com.example.bestonlinestore.orders.dtos;


public record OrderUpdateRequest(
        int customerId,
        int ammount,
        String shippingAddres

){}
