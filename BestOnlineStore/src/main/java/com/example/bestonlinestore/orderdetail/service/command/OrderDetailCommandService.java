package com.example.bestonlinestore.orderdetail.service.command;

import com.example.bestonlinestore.orderdetail.dtos.OrderDetailCreateRequest;
import com.example.bestonlinestore.orderdetail.dtos.OrderDetailPatchRequest;
import com.example.bestonlinestore.orderdetail.dtos.OrderDetailResponse;

public interface OrderDetailCommandService {
    OrderDetailResponse create(OrderDetailCreateRequest req);
    OrderDetailResponse patch(Long orderDetailId, OrderDetailPatchRequest req);
    OrderDetailResponse delete(Long orderDetailId);
}
