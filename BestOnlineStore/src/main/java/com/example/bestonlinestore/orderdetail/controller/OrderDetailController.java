package com.example.bestonlinestore.orderdetail.controller;

import com.example.bestonlinestore.orderdetail.dtos.OrderDetailCreateRequest;
import com.example.bestonlinestore.orderdetail.dtos.OrderDetailPatchRequest;
import com.example.bestonlinestore.orderdetail.dtos.OrderDetailPutRequest;
import com.example.bestonlinestore.orderdetail.dtos.OrderDetailResponse;
import com.example.bestonlinestore.orderdetail.model.OrderDetail;
import com.example.bestonlinestore.orderdetail.service.command.OrderDetailCommandService;
import com.example.bestonlinestore.orderdetail.service.query.OrderDetailQueryService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/online-store/orderdetails")
@Slf4j
public class OrderDetailController {

    private OrderDetailCommandService orderDetailCommandService;
    private OrderDetailQueryService orderDetailQueryService;

    public OrderDetailController(OrderDetailCommandService orderDetailCommandService,OrderDetailQueryService orderDetailQueryService){
        this.orderDetailCommandService = orderDetailCommandService;
        this.orderDetailQueryService = orderDetailQueryService;
    }

    @GetMapping
    public ResponseEntity<List<OrderDetailResponse>> getAll(){
        log.info("HTTP GET /api/v1/online-store/orderdetails/all");
        return ResponseEntity.status(HttpStatus.OK).body(orderDetailQueryService.getAllOrderDetails());
    }

    @GetMapping("/{orderDetailId}")
    public ResponseEntity<OrderDetailResponse> getById(@PathVariable Long orderDetailId){
        log.info("HTTP GET BY ID /api/v1/online-store/orderdetails/{}", orderDetailId);
        return ResponseEntity.status(HttpStatus.OK).body(orderDetailQueryService.getOrderDetailById(orderDetailId));
    }

    @DeleteMapping("/{orderDetailId}")
    public ResponseEntity<OrderDetailResponse> delete(@PathVariable Long orderDetailId){
        log.info("HTTP DELETE /api/v1/online-store/orderdetails/{}", orderDetailId);
        return ResponseEntity.status(HttpStatus.OK).body(orderDetailCommandService.delete(orderDetailId));
    }

    @PatchMapping("/{orderDetailId}")
    public ResponseEntity<OrderDetailResponse> patch(@PathVariable Long orderDetailId, @Valid @RequestBody OrderDetailPatchRequest patched){
        log.info("HTTP PATCH /api/v1/online-store/orderdetails/{}", orderDetailId);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(orderDetailCommandService.patch(orderDetailId, patched));
    }

    @PutMapping("/{orderDetailId}")
    public ResponseEntity<OrderDetailResponse> update(@PathVariable Long orderDetailId, @Valid @RequestBody OrderDetailPutRequest updated){
        log.info("HTTP PUT /api/v1/online-store/orderdetails/{}", orderDetailId);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(orderDetailCommandService.update(orderDetailId,updated));
    }

    @PostMapping("/add")
    public ResponseEntity<OrderDetailResponse> add(@Valid @RequestBody OrderDetailCreateRequest created){
        log.info("HTTP ADD /api/v1/online-store/orderdetails/add");
        return ResponseEntity.status(HttpStatus.CREATED).body(orderDetailCommandService.create(created));
    }


}
