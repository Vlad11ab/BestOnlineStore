package com.example.bestonlinestore.orders.mappers;

import com.example.bestonlinestore.orders.dtos.OrderCreateRequest;
import com.example.bestonlinestore.orders.dtos.OrderResponse;
import com.example.bestonlinestore.orders.model.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {

    public Order toEntity(OrderCreateRequest req){
        if(req == null) return null;

        return Order.builder()
                .amount(req.amount())
                .shippingAddres(req.shippingAddres())
                .build();
    }

    public OrderResponse toDto(Order order){
        Long userId = (order.getUser() != null) ? order.getUser().getId() : null;
        return new OrderResponse(
                order.getId(),
                order.getAmount(),
                order.getShippingAddres(),
                userId
        );
    }
}
