package com.mengzhou.orders.controller;

import com.mengzhou.orders.dto.OrderRequest;
import com.mengzhou.orders.model.Order;
import com.mengzhou.orders.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<Order> submitOrder(@RequestBody OrderRequest request) {
        Order order = orderService.submitOrder(request);
        return ResponseEntity.accepted().body(order);
    }
}
