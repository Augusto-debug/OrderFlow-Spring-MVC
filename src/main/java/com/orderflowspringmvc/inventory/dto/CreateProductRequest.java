package com.orderflowspringmvc.inventory.dto;

import java.math.BigDecimal;

public record CreateProductRequest(String name, String description, BigDecimal price) {
}
