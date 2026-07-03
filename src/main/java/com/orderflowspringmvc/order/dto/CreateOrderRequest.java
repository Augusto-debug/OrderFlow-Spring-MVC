package com.orderflowspringmvc.order.dto;

import java.util.List;
import java.util.UUID;

public record CreateOrderRequest(UUID customerId, List<CreateOrderItemRequest> items) {
}
