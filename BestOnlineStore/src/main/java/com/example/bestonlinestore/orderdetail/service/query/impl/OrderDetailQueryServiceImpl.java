package com.example.bestonlinestore.orderdetail.service.query.impl;

import com.example.bestonlinestore.orderdetail.dtos.OrderDetailResponse;
import com.example.bestonlinestore.orderdetail.exceptions.OrderDetailNotFoundException;
import com.example.bestonlinestore.orderdetail.mappers.OrderDetailMapper;
import com.example.bestonlinestore.orderdetail.model.OrderDetail;
import com.example.bestonlinestore.orderdetail.repository.OrderDetailRepository;
import com.example.bestonlinestore.orderdetail.service.query.OrderDetailQueryService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class OrderDetailQueryServiceImpl implements OrderDetailQueryService {

    private OrderDetailRepository orderDetailRepository;
    private OrderDetailMapper orderDetailMapper;

    public OrderDetailQueryServiceImpl(OrderDetailRepository orderDetailRepository, OrderDetailMapper orderDetailMapper){
        this.orderDetailRepository = orderDetailRepository;
        this.orderDetailMapper = orderDetailMapper;

//        this.getAllOrderDetails();
//        this.getOrderDetailById(1L);
    }

    @Override
    @Transactional
    public List<OrderDetailResponse> getAllOrderDetails() {
        System.out.println("Get All OrderDetails: ");
        return orderDetailRepository.findAll()
                .stream()
                .map(orderDetailMapper::toDto)
                .toList();
    }

    @Override
    @Transactional
    public OrderDetailResponse getOrderDetailById(Long orderDetailId) {
        System.out.println("Get OrderDetail By Id: ");
        OrderDetail orderDetail = orderDetailRepository.findById(orderDetailId)
                .orElseThrow(()-> new OrderDetailNotFoundException(orderDetailId));

        return orderDetailMapper.toDto(orderDetail);
    }
}
