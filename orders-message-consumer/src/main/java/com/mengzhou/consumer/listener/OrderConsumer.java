package com.mengzhou.consumer.listener;

import com.mengzhou.consumer.model.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderConsumer {

    private static final Logger log = LoggerFactory.getLogger(OrderConsumer.class);

    @RabbitListener(queues = "${order.queue.name:order.queue}")
    public void consume(Order order) {
        log.info("Consumed order: {}", order);
        System.out.println(">>> CONSUMED ORDER: " + order);
        // Throw so message is nacked and sent to dead-letter queue (for testing DLQ)
        throw new RuntimeException("Simulated failure - message will go to DLQ");
    }
}
