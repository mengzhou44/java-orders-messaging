package com.mengzhou.orders.model;

import java.io.Serializable;
import java.time.Instant;
import java.util.List;

public class Order implements Serializable {

    private String id;
    private String customerName;
    private Instant orderedAt;
    private List<OrderItem> items;

    public Order() {
    }

    public Order(String id, String customerName, Instant orderedAt, List<OrderItem> items) {
        this.id = id;
        this.customerName = customerName;
        this.orderedAt = orderedAt;
        this.items = items;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Instant getOrderedAt() {
        return orderedAt;
    }

    public void setOrderedAt(Instant orderedAt) {
        this.orderedAt = orderedAt;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }
}
