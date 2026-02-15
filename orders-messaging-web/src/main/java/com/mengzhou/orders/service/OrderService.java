package com.mengzhou.orders.service;

import com.mengzhou.orders.dto.OrderItemRequest;
import com.mengzhou.orders.dto.OrderRequest;
import com.mengzhou.orders.messaging.OrderPublisher;
import com.mengzhou.orders.model.Order;
import com.mengzhou.orders.model.OrderItem;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    private final OrderPublisher orderPublisher;

    public OrderService(OrderPublisher orderPublisher) {
        this.orderPublisher = orderPublisher;
    }

    public Order submitOrder(OrderRequest request) {
        List<OrderItem> items = request.getItems() == null ? List.of() : request.getItems().stream()
                .map(req -> new OrderItem(
                        req.getProductName(),
                        req.getSku(),
                        req.getQuantity(),
                        req.getUnitPrice()))
                .toList();
        Order order = new Order(
                UUID.randomUUID().toString(),
                request.getCustomerName(),
                Instant.now(),
                items
        );
        orderPublisher.publish(order);
        return order;
    }
}
