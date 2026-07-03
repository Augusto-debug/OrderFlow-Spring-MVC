package com.orderflowspringmvc.order.messaging;

import com.orderflowspringmvc.order.event.OrderCreatedEvent;

public interface OrderEventPublisher {

    void publish(OrderCreatedEvent event);
}
