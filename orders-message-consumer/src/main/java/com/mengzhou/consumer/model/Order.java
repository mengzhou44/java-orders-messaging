package com.mengzhou.consumer.model;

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

    @Override
    public String toString() {
        return "Order{id='" + id + "', customerName='" + customerName + "', orderedAt=" + orderedAt
                + ", items=" + items + "}";
    }
}
