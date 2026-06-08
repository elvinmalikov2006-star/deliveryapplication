package com.example.msnotificationservice.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    private final String queueName = "notification.created.queue";
    private final String exchangeName = "notification.created.exchange";
    private final String routingKey = "notification.created.key";

    private final String queueName1 = "notification.delivered.queue";
    private final String exchangeName1 = "notification.delivered.exchange";
    private final String routingKey1 = "notification.delivered.key";

    private final String queueName2 = "notification.assigned.queue";
    private final String exchangeName2 = "notification.assigned.exchange";
    private final String routingKey2 = "notification.assigned.key";


    @Bean
    public Queue notificationCreatedQueue(){
        return QueueBuilder.durable(queueName).build();
    }

    @Bean
    public DirectExchange notificationCreatedExchange(){
        return new DirectExchange(exchangeName);
    }

    @Bean
    public Binding notificationCreatedBinding(){
        return BindingBuilder
                .bind(notificationCreatedQueue())
                .to(notificationCreatedExchange())
                .with(routingKey);
    }


    @Bean
    public Queue notificationDeliveredQueue(){
        return QueueBuilder.durable(queueName1).build();
    }

    @Bean
    public DirectExchange notificationDeliveredExchange(){
        return new DirectExchange(exchangeName1);
    }

    @Bean
    public Binding notificationDeliveredBinding(){
        return BindingBuilder
                .bind(notificationDeliveredQueue())
                .to(notificationDeliveredExchange())
                .with(routingKey1);
    }


    @Bean
    public Queue notificationAssignedQueue(){
        return QueueBuilder.durable(queueName2).build();
    }

    @Bean
    public DirectExchange notificationAssignedExchange(){
        return new DirectExchange(exchangeName2);
    }

    @Bean
    public Binding notificationAssignedBinding(){
        return BindingBuilder
                .bind(notificationAssignedQueue())
                .to(notificationAssignedExchange())
                .with(routingKey2);
    }
}
