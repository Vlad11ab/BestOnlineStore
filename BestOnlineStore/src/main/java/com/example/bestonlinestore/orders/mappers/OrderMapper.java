package com.example.bestonlinestore.orders.mappers;

import com.example.bestonlinestore.orders.dtos.OrderCreateRequest;
import com.example.bestonlinestore.orders.dtos.OrderResponse;
import com.example.bestonlinestore.orders.model.Order;
import com.example.bestonlinestore.products.mappers.ProductMapper;
import com.example.bestonlinestore.users.mappers.UserMapper;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {

    private ProductMapper productMapper;
    private UserMapper userMapper;

    public OrderMapper(ProductMapper productMapper,UserMapper userMapper){
        this.productMapper = productMapper;
        this.userMapper = userMapper;
    }

    public Order toEntity(OrderCreateRequest req){
        if(req == null) return null;

        return Order.builder()
                .amount(req.amount())
                .shippingAddress(req.shippingAddress())
                .build();
    }

    public OrderResponse toDto(Order order){

        return new OrderResponse(
                order.getId(),
                order.getAmount(),
                order.getShippingAddress(),
                userMapper.toDto(order.getUser()),
                order.getOrderdetails() == null ? java.util.Collections.emptyList() :  order.getOrderdetails().stream().map(od->productMapper.toDto(od.getProduct())).toList()
        );
    }


}
