package com.example.bestonlinestore.orderdetail.service.query;

import com.example.bestonlinestore.orderdetail.dtos.OrderDetailResponse;

import java.util.List;

public interface OrderDetailQueryService {

    List<OrderDetailResponse> getAllOrderDetails();
    OrderDetailResponse getOrderDetailById(Long orderDetailId);
}
