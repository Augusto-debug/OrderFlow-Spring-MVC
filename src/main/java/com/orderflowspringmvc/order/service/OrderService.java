package com.orderflowspringmvc.order.service;

import com.orderflowspringmvc.common.exception.BusinessException;
import com.orderflowspringmvc.order.dto.CreateOrderItemRequest;
import com.orderflowspringmvc.order.dto.CreateOrderRequest;
import com.orderflowspringmvc.order.dto.OrderResponse;
import com.orderflowspringmvc.order.dto.OrderStatusResponse;
import com.orderflowspringmvc.order.event.OrderCreatedEvent;
import com.orderflowspringmvc.order.event.OrderCreatedItemEvent;
import com.orderflowspringmvc.order.messaging.OrderEventPublisher;
import com.orderflowspringmvc.order.model.Order;
import com.orderflowspringmvc.order.model.OrderItem;
import com.orderflowspringmvc.order.model.OrderStatus;
import com.orderflowspringmvc.order.repository.InMemoryOrderRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final InMemoryOrderRepository orderRepository;
    private final OrderEventPublisher orderEventPublisher;

    public OrderService(InMemoryOrderRepository orderRepository, OrderEventPublisher orderEventPublisher) {
        this.orderRepository = orderRepository;
        this.orderEventPublisher = orderEventPublisher;
    }

    public OrderResponse create(CreateOrderRequest request) {
        validateCreateOrderRequest(request);

        List<OrderItem> items = request.items().stream()
                .map(this::toOrderItem)
                .toList();
        BigDecimal totalAmount = items.stream()
                .map(OrderItem::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = new Order(
                UUID.randomUUID(),
                request.customerId() == null ? UUID.randomUUID() : request.customerId(),
                OrderStatus.PENDING,
                totalAmount,
                items
        );

        order.changeStatus(OrderStatus.WAITING_INVENTORY);
        orderRepository.save(order);
        orderEventPublisher.publish(toOrderCreatedEvent(order));
        return OrderResponse.from(order);
    }

    public List<OrderResponse> list() {
        return orderRepository.findAll().stream()
                .sorted(Comparator.comparing(Order::getCreatedAt))
                .map(OrderResponse::from)
                .toList();
    }

    public OrderResponse getById(UUID id) {
        return OrderResponse.from(findOrder(id));
    }

    public OrderResponse cancel(UUID id) {
        Order order = findOrder(id);
        if (order.getStatus() == OrderStatus.DELIVERED || order.getStatus() == OrderStatus.OUT_FOR_DELIVERY) {
            throw new BusinessException("Order cannot be cancelled after delivery has started");
        }
        if (order.getStatus() == OrderStatus.CONFIRMED) {
            throw new BusinessException("Confirmed order cannot be cancelled in this version");
        }

        order.changeStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
        return OrderResponse.from(order);
    }

    public OrderStatusResponse status(UUID id) {
        Order order = findOrder(id);
        return new OrderStatusResponse(order.getId(), order.getStatus());
    }

    private OrderItem toOrderItem(CreateOrderItemRequest itemRequest) {
        String productName = "Product " + itemRequest.productId().toString().substring(0, 8);
        return new OrderItem(UUID.randomUUID(), itemRequest.productId(), productName, itemRequest.quantity(), BigDecimal.ZERO);
    }

    private OrderCreatedEvent toOrderCreatedEvent(Order order) {
        List<OrderCreatedItemEvent> items = order.getItems().stream()
                .map(item -> new OrderCreatedItemEvent(
                        item.getProductId(),
                        item.getProductName(),
                        item.getQuantity(),
                        item.getUnitPrice()
                ))
                .toList();
        return new OrderCreatedEvent(UUID.randomUUID(), order.getId(), order.getCustomerId(), items, LocalDateTime.now());
    }

    private Order findOrder(UUID id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Order not found"));
    }

    private void validateCreateOrderRequest(CreateOrderRequest request) {
        if (request == null || request.items() == null || request.items().isEmpty()) {
            throw new BusinessException("Order must have at least one item");
        }
        for (CreateOrderItemRequest item : request.items()) {
            if (item == null || item.productId() == null) {
                throw new BusinessException("Product id is required for every item");
            }
            if (item.quantity() == null || item.quantity() <= 0) {
                throw new BusinessException("Item quantity must be greater than zero");
            }
        }
    }
}
