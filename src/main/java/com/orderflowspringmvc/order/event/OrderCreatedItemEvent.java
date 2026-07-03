package com.orderflowspringmvc.order.event;

import java.math.BigDecimal;
import java.util.UUID;

public record OrderCreatedItemEvent(UUID productId, String productName, int quantity, BigDecimal unitPrice) {
}
