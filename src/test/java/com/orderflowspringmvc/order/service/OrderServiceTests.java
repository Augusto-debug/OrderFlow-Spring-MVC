package com.orderflowspringmvc.order.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.orderflowspringmvc.common.exception.BusinessException;
import com.orderflowspringmvc.order.dto.CreateOrderItemRequest;
import com.orderflowspringmvc.order.dto.CreateOrderRequest;
import com.orderflowspringmvc.order.dto.OrderResponse;
import com.orderflowspringmvc.order.model.OrderStatus;
import com.orderflowspringmvc.order.repository.InMemoryOrderRepository;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class OrderServiceTests {

    @Test
    void createOrderStartsWaitingInventory() {
        OrderService service = new OrderService(new InMemoryOrderRepository(), event -> { });

        OrderResponse order = service.create(new CreateOrderRequest(
                UUID.randomUUID(),
                List.of(new CreateOrderItemRequest(UUID.randomUUID(), 2))
        ));

        assertThat(order.status()).isEqualTo(OrderStatus.WAITING_INVENTORY);
        assertThat(order.items()).hasSize(1);
    }

    @Test
    void createOrderRejectsEmptyItems() {
        OrderService service = new OrderService(new InMemoryOrderRepository(), event -> { });

        assertThatThrownBy(() -> service.create(new CreateOrderRequest(UUID.randomUUID(), List.of())))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Order must have at least one item");
    }
}
