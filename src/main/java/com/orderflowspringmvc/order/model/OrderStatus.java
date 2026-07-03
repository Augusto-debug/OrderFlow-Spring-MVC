package com.orderflowspringmvc.order.model;

public enum OrderStatus {
    PENDING,
    WAITING_INVENTORY,
    CONFIRMED,
    CANCELLED,
    REJECTED,
    OUT_FOR_DELIVERY,
    DELIVERED
}
