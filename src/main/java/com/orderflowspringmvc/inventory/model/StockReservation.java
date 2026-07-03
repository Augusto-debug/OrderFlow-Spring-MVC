package com.orderflowspringmvc.inventory.model;

import java.time.LocalDateTime;
import java.util.UUID;

public record StockReservation(
        UUID id,
        UUID orderId,
        UUID productId,
        int quantity,
        ReservationStatus status,
        LocalDateTime createdAt
) {
}
