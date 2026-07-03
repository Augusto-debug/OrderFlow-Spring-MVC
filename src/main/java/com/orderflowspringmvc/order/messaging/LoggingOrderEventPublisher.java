package com.orderflowspringmvc.order.messaging;

import com.orderflowspringmvc.order.event.OrderCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class LoggingOrderEventPublisher implements OrderEventPublisher {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingOrderEventPublisher.class);

    @Override
    public void publish(OrderCreatedEvent event) {
        LOGGER.info("OrderCreatedEvent prepared for order {}", event.orderId());
    }
}
