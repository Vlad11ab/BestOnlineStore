package com.example.bestonlinestore.orders.service.command.impl;

import com.example.bestonlinestore.orders.dtos.OrderCreateRequest;
import com.example.bestonlinestore.orders.dtos.OrderPatchRequest;
import com.example.bestonlinestore.orders.dtos.OrderPutRequest;
import com.example.bestonlinestore.orders.dtos.OrderResponse;
import com.example.bestonlinestore.orders.exceptions.OrderNotFoundException;
import com.example.bestonlinestore.orders.mappers.OrderMapper;
import com.example.bestonlinestore.orders.model.Order;
import com.example.bestonlinestore.orders.repository.OrderRepository;
import com.example.bestonlinestore.orders.service.command.OrderCommandService;
import com.example.bestonlinestore.users.exceptions.UserNotFoundException;
import com.example.bestonlinestore.users.model.User;
import com.example.bestonlinestore.users.repository.UserRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class OrderCommandServiceImpl implements OrderCommandService {

    private OrderRepository orderRepository;
    private OrderMapper orderMapper;
    private UserRepository userRepository;

    public OrderCommandServiceImpl(OrderRepository orderRepository,OrderMapper orderMapper,UserRepository userRepository){
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public OrderResponse create(OrderCreateRequest req) {
        Order order = orderMapper.toEntity(req);

        if(req.userId() != null){
            User user = userRepository.findById(req.userId())
                    .orElseThrow(()->new UserNotFoundException(req.userId()));
            order.setUser(user);
        }

        Order savedOrder = orderRepository.save(order);
        return orderMapper.toDto(savedOrder);
    }

    @Override
    @Transactional
    public OrderResponse patch(Long orderId, OrderPatchRequest req) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(()->new OrderNotFoundException(orderId));

        if(req.amount() != null){
            order.setAmount(req.amount());
        }
        if(req.shippingAddress() != null){
            order.setShippingAddress(req.shippingAddress());
        }
        if(req.userId() != null){
            User user = userRepository.findById(req.userId())
                            .orElseThrow(()-> new UserNotFoundException(req.userId()));
            order.setUser(user);
        }

        return orderMapper.toDto(order);
    }

    @Override
    @Transactional
    public OrderResponse update(Long orderId, OrderPutRequest req) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        order.setAmount(req.amount());
        order.setShippingAddress(req.shippingAddress());

        if (req.userId() != null) {
            User user = userRepository.findById(req.userId())
                    .orElseThrow(() -> new UserNotFoundException(req.userId()));
            order.setUser(user);
        }

        return orderMapper.toDto(order);
    }

    @Override
    @Transactional
    public OrderResponse delete(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(()->new OrderNotFoundException(orderId));

        orderRepository.delete(order);
        return orderMapper.toDto(order);
    }
}
