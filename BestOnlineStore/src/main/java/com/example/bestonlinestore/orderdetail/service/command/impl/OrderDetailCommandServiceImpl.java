package com.example.bestonlinestore.orderdetail.service.command.impl;

import com.example.bestonlinestore.orderdetail.dtos.OrderDetailCreateRequest;
import com.example.bestonlinestore.orderdetail.dtos.OrderDetailPatchRequest;
import com.example.bestonlinestore.orderdetail.dtos.OrderDetailPutRequest;
import com.example.bestonlinestore.orderdetail.dtos.OrderDetailResponse;
import com.example.bestonlinestore.orderdetail.exceptions.OrderDetailNotFoundException;
import com.example.bestonlinestore.orderdetail.mappers.OrderDetailMapper;
import com.example.bestonlinestore.orderdetail.model.OrderDetail;
import com.example.bestonlinestore.orderdetail.repository.OrderDetailRepository;
import com.example.bestonlinestore.orderdetail.service.command.OrderDetailCommandService;
import com.example.bestonlinestore.orders.exceptions.OrderNotFoundException;
import com.example.bestonlinestore.orders.model.Order;
import com.example.bestonlinestore.orders.repository.OrderRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import static java.sql.Types.NULL;

@Component
public class OrderDetailCommandServiceImpl implements OrderDetailCommandService {

    private OrderDetailRepository orderDetailRepository;
    private OrderDetailMapper orderDetailMapper;
    private OrderRepository orderRepository;

    public OrderDetailCommandServiceImpl(OrderDetailRepository orderDetailRepository,OrderDetailMapper orderDetailMapper, OrderRepository orderRepository){
        this.orderDetailRepository = orderDetailRepository;
        this.orderDetailMapper = orderDetailMapper;
        this.orderRepository = orderRepository;

    }


    @Override
    @Transactional
    public OrderDetailResponse create(OrderDetailCreateRequest req) {
        OrderDetail orderDetail = orderDetailMapper.toEntity(req);
        if(req.orderId() != null){
            Order order = orderRepository.findById(req.orderId())
                    .orElseThrow(()->new OrderNotFoundException(req.orderId()));
            orderDetail.setOrder(order);
        }

        OrderDetail savedOrderDetail = orderDetailRepository.save(orderDetail);
        return orderDetailMapper.toDto(savedOrderDetail);
    }

    @Override
    @Transactional
    public OrderDetailResponse patch(Long orderDetailId, OrderDetailPatchRequest req) {
        OrderDetail orderDetail = orderDetailRepository.findById(orderDetailId)
                .orElseThrow(()->new OrderDetailNotFoundException(orderDetailId));

        if(req.price() != null){
            orderDetail.setPrice(req.price());
        }
        if(req.quantity() != null){
            orderDetail.setQuantity(req.quantity());
        }
        if(req.orderId() != null){
            Order order = orderRepository.findById(req.orderId())
                    .orElseThrow(()->new OrderNotFoundException(req.orderId()));
            orderDetail.setOrder(order);
        }

        return orderDetailMapper.toDto(orderDetail);
    }

    @Override
    @Transactional
    public OrderDetailResponse update(Long orderDetailId, OrderDetailPutRequest req) {
        OrderDetail orderDetail = orderDetailRepository.findById(orderDetailId)
                .orElseThrow(()->new OrderDetailNotFoundException(orderDetailId));

        orderDetail.setPrice(req.price());
        orderDetail.setQuantity(req.quantity());

        if(req.orderId() != null){
            Order order = orderRepository.findById(req.orderId())
                    .orElseThrow(()->new OrderNotFoundException(req.orderId()));
            orderDetail.setOrder(order);
        }

        return orderDetailMapper.toDto(orderDetail);
    }

    @Override
    @Transactional
    public OrderDetailResponse delete(Long orderDetailId) {
        OrderDetail orderDetail = orderDetailRepository.findById(orderDetailId)
                .orElseThrow(()->new OrderDetailNotFoundException(orderDetailId));

        orderDetailRepository.delete(orderDetail);
        return orderDetailMapper.toDto(orderDetail);
    }
}
