package com.example.bestonlinestore.orders.service.query;

import com.example.bestonlinestore.orders.dtos.OrderResponse;

import java.util.List;

public interface OrderQueryService {

    List<OrderResponse> getAllOrders();
    OrderResponse getOrderById(Long orderId);

}
