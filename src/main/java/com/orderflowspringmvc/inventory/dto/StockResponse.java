package com.orderflowspringmvc.inventory.dto;

import com.orderflowspringmvc.inventory.model.Stock;
import java.time.LocalDateTime;
import java.util.UUID;

public record StockResponse(UUID productId, int availableQuantity, int reservedQuantity, LocalDateTime updatedAt) {

    public static StockResponse from(Stock stock) {
        return new StockResponse(
                stock.getProductId(),
                stock.getAvailableQuantity(),
                stock.getReservedQuantity(),
                stock.getUpdatedAt()
        );
    }
}
