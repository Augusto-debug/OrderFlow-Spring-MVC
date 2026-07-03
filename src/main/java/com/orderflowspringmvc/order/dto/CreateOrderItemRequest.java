package com.orderflowspringmvc.order.dto;

import java.util.UUID;

public record CreateOrderItemRequest(UUID productId, Integer quantity) {
}
