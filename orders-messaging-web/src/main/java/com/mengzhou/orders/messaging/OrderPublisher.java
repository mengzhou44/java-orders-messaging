package com.mengzhou.orders.messaging;

import com.mengzhou.orders.model.Order;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class OrderPublisher {

    private final RabbitTemplate rabbitTemplate;
    private final String orderQueueName;

    public OrderPublisher(RabbitTemplate rabbitTemplate,
                         @Value("${order.queue.name:order.queue}") String orderQueueName) {
        this.rabbitTemplate = rabbitTemplate;
        this.orderQueueName = orderQueueName;
    }

    public void publish(Order order) {
        rabbitTemplate.convertAndSend(orderQueueName, order);
    }
}
