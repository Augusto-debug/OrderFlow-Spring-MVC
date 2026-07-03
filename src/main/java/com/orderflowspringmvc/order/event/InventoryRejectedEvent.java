package com.orderflowspringmvc.order.event;

import java.time.LocalDateTime;
import java.util.UUID;

public record InventoryRejectedEvent(UUID eventId, UUID orderId, String reason, LocalDateTime occurredAt) {
}
