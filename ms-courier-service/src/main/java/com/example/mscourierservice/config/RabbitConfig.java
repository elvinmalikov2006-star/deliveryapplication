package com.example.mscourierservice.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    private final String queueName = "courier.assigned.queue";
    private final String exchangeName = "courier.assigned.exchange";
    private final String routingKey = "courier.assigned.key";

    private final String queueName1 = "courier.delivered.queue";
    private final String exchangeName1 = "courier.delivered.exchange";
    private final String routingKey1 = "courier.delivered.key";


    @Bean
    public Queue courierAssignedQueue(){
        return QueueBuilder.durable(queueName).build();
    }

    @Bean
    public DirectExchange courierAssignedExchange(){
        return new DirectExchange(exchangeName);
    }

    @Bean
    public Binding courierAssignedBinding(){
        return BindingBuilder
                .bind(courierAssignedQueue())
                .to(courierAssignedExchange())
                .with(routingKey);
    }



    @Bean
    public Queue courierDeliveredQueue(){
        return QueueBuilder.durable(queueName1).build();
    }

    @Bean
    public DirectExchange courierDeliveredExchange(){
        return new DirectExchange(exchangeName1);
    }

    @Bean
    public Binding courierDeliveredBinding(){
        return BindingBuilder
                .bind(courierDeliveredQueue())
                .to(courierDeliveredExchange())
                .with(routingKey1);
    }
}
