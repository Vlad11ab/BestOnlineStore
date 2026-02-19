package com.example.bestonlinestore.orderdetail.mappers;

import com.example.bestonlinestore.orderdetail.dtos.OrderDetailCreateRequest;
import com.example.bestonlinestore.orderdetail.dtos.OrderDetailResponse;
import com.example.bestonlinestore.orderdetail.model.OrderDetail;
import org.springframework.stereotype.Component;

@Component
public class OrderDetailMapper {

    public OrderDetail toEntity(OrderDetailCreateRequest req){
        if(req == null) return null;

        return OrderDetail.builder()
                .price(req.price())
                .quantity(req.quantity())
                .build();
    }

    public OrderDetailResponse toDto(OrderDetail orderDetail){
        Long orderId = (orderDetail.getOrder() != null) ? orderDetail.getOrder().getId() : null;
        return new OrderDetailResponse(
                orderDetail.getId(),
                orderDetail.getPrice(),
                orderDetail.getQuantity(),
                orderId
        );
    }

}
