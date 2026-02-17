package com.example.bestonlinestore.orderdetail.exceptions;

public class OrderDetailNotFoundException extends RuntimeException {
    public OrderDetailNotFoundException(Long orderDetailId) {
        super("ORDER_DETAIL_NOT_FOUND_EXCEPTION");
    }
}
