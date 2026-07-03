package com.orderflowspringmvc.order.dto;

import com.orderflowspringmvc.order.model.OrderStatus;
import java.util.UUID;

public record OrderStatusResponse(UUID id, OrderStatus status) {
}
