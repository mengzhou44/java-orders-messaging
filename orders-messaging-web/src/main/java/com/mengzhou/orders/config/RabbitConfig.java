package com.mengzhou.orders.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Value("${order.queue.name:order.queue}")
    private String orderQueueName;

    @Value("${order.dlx:order.dlx}")
    private String orderDlxName;

    @Value("${order.dlq.routing-key:order.dead}")
    private String orderDlqRoutingKey;

    @Bean
    public Queue orderQueue() {
        return QueueBuilder.durable(orderQueueName)
                .deadLetterExchange(orderDlxName)
                .deadLetterRoutingKey(orderDlqRoutingKey)
                .build();
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
