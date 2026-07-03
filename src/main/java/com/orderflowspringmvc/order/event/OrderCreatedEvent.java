package com.orderflowspringmvc.order.event;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record OrderCreatedEvent(
        UUID eventId,
        UUID orderId,
        UUID customerId,
        List<OrderCreatedItemEvent> items,
        LocalDateTime occurredAt
) {
}
