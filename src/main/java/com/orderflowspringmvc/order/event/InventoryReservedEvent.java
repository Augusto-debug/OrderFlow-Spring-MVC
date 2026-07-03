package com.orderflowspringmvc.order.event;

import java.time.LocalDateTime;
import java.util.UUID;

public record InventoryReservedEvent(UUID eventId, UUID orderId, LocalDateTime occurredAt) {
}
