package com.orderflowspringmvc.order.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class Order {

    private final UUID id;
    private final UUID customerId;
    private OrderStatus status;
    private final BigDecimal totalAmount;
    private final List<OrderItem> items;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Order(UUID id, UUID customerId, OrderStatus status, BigDecimal totalAmount, List<OrderItem> items) {
        this.id = id;
        this.customerId = customerId;
        this.status = status;
        this.totalAmount = totalAmount;
        this.items = List.copyOf(items);
        this.createdAt = LocalDateTime.now();
        this.updatedAt = createdAt;
    }

    public void changeStatus(OrderStatus status) {
        this.status = status;
        this.updatedAt = LocalDateTime.now();
    }

    public UUID getId() {
        return id;
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
