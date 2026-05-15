package com.example.mscourierservice.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    private final String queueName = "courier.queue";
    private final String exchangeName = "courier.exchange";
    private final String routingKey = "courier.key";

    @Bean
    public Queue courierQueue(){
        return QueueBuilder.durable(queueName).build();
    }

    @Bean
    public DirectExchange courierExchange(){
        return new DirectExchange(exchangeName);
    }

    @Bean
    public Binding courierBinding(){
        return BindingBuilder
                .bind(courierQueue())
                .to(courierExchange())
                .with(routingKey);
    }
}
