package com.example.bestonlinestore.orders.service.command;

import com.example.bestonlinestore.orders.dtos.OrderCreateRequest;
import com.example.bestonlinestore.orders.dtos.OrderPatchRequest;
import com.example.bestonlinestore.orders.dtos.OrderPutRequest;
import com.example.bestonlinestore.orders.dtos.OrderResponse;

public interface OrderCommandService {
    OrderResponse create(OrderCreateRequest req);
    OrderResponse patch(Long orderId, OrderPatchRequest req);
    OrderResponse update(Long orderId, OrderPutRequest req);
    OrderResponse delete(Long orderId);
}
