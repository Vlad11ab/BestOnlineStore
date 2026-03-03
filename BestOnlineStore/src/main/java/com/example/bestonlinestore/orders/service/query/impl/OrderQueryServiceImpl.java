package com.example.bestonlinestore.orders.service.query.impl;

import com.example.bestonlinestore.orders.dtos.OrderResponse;
import com.example.bestonlinestore.orders.exceptions.OrderNotFoundException;
import com.example.bestonlinestore.orders.mappers.OrderMapper;
import com.example.bestonlinestore.orders.model.Order;
import com.example.bestonlinestore.orders.repository.OrderRepository;
import com.example.bestonlinestore.orders.service.query.OrderQueryService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class OrderQueryServiceImpl implements OrderQueryService {

    private OrderRepository orderRepository;
    private OrderMapper orderMapper;

    public OrderQueryServiceImpl(OrderRepository orderRepository, OrderMapper orderMapper){
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;


//        this.getAllOrders();
//        this.getOrderById(1L);
    }

    @Override
    @Transactional
    public List<OrderResponse> getAllOrders() {
        System.out.println("Get All Orders: ");
        return orderRepository.findAll()
                .stream()
                .map(orderMapper::toDto)
                .toList();
    }



    @Override
    @Transactional
    public OrderResponse getOrderById(Long orderId) {
        System.out.println("Get Order By Id: ");
        Order order = orderRepository.findById(orderId)
                .orElseThrow(()-> new OrderNotFoundException(orderId));

        return orderMapper.toDto(order);
    }
}
