package com.mengzhou.consumer.listener;

import com.mengzhou.consumer.model.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class DeadLetterOrderConsumer {

    private static final Logger log = LoggerFactory.getLogger(DeadLetterOrderConsumer.class);

    @RabbitListener(queues = "${order.queue.dlq:order.queue.dlq}")
    public void consumeDeadMessage(Order order) {
        log.error("DEAD LETTER received: {}", order);
        System.out.println(">>> DEAD MESSAGE: " + order);
    }
}
