package com.example.bestonlinestore.orders.exceptions;

public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(Long orderId) {
        super("ORDER_NOT_FOUND_EXCEPTION");
    }
}
