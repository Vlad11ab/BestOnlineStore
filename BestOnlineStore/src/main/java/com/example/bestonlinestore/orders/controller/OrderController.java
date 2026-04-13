package com.example.bestonlinestore.orders.controller;

import com.example.bestonlinestore.orders.dtos.*;
import com.example.bestonlinestore.orders.service.command.OrderCommandService;
import com.example.bestonlinestore.orders.service.query.OrderQueryService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/online-store/orders")
@Slf4j
public class OrderController {

    private final OrderCommandService orderCommandService;
    private final OrderQueryService orderQueryService;

    public OrderController(OrderCommandService orderCommandService, OrderQueryService orderQueryService) {
        this.orderCommandService = orderCommandService;
        this.orderQueryService = orderQueryService;
    }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> getAll() {
        log.info("HTTP GET /api/v1/online-store/orders/all");
        return ResponseEntity.status(HttpStatus.OK).body(orderQueryService.getAllOrders());
    }

    @GetMapping("{orderId}")
    public ResponseEntity<OrderResponse> getById(@PathVariable Long orderId){
        log.info("HTTP GET BY ID /api/v1/online-store/orders/{}", orderId);
        return ResponseEntity.status(HttpStatus.OK).body(orderQueryService.getOrderById(orderId));
    }

    @PostMapping("/add")
    public ResponseEntity<OrderResponse> add(@Valid @RequestBody OrderCreateRequest order) {
        log.info("HTTP POST /api/v1/online-store/orders/add");
        return ResponseEntity.status(HttpStatus.CREATED).body(orderCommandService.create(order));
    }

    @PatchMapping("/{orderId}")
    public ResponseEntity<OrderResponse> patch(@PathVariable Long orderId, @Valid @RequestBody OrderPatchRequest patched) {
        log.info("HTTP PATCH /api/v1/online-store/orders/{}", orderId);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(orderCommandService.patch(orderId, patched));
    }

    @PutMapping("/{orderId}")
    public ResponseEntity<OrderResponse> update(@PathVariable Long orderId, @Valid @RequestBody OrderPutRequest updated) {
        log.info("HTTP PUT /api/v1/online-store/orders/{}", orderId);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(orderCommandService.update(orderId, updated));
    }

    @DeleteMapping("/{orderId}")
    public ResponseEntity<Void> delete(@PathVariable Long orderId) {
        log.info("HTTP DELETE /api/v1/online-store/orders/{}", orderId);
        orderCommandService.delete(orderId);
        return ResponseEntity.noContent().build();
    }
}