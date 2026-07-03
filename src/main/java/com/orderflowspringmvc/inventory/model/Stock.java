package com.orderflowspringmvc.inventory.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Stock {

    private final UUID productId;
    private int availableQuantity;
    private int reservedQuantity;
    private LocalDateTime updatedAt;

    public Stock(UUID productId) {
        this.productId = productId;
        this.updatedAt = LocalDateTime.now();
    }

    public void add(int quantity) {
        availableQuantity += quantity;
        updatedAt = LocalDateTime.now();
    }

    public UUID getProductId() {
        return productId;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public int getReservedQuantity() {
        return reservedQuantity;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
