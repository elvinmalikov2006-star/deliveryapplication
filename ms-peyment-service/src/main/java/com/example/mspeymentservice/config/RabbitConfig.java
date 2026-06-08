package com.example.mspeymentservice.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    private final String queueName = "payment.created.queue";
    private final String exchangeName = "payment.created.exchange";
    private final String routingKey = "payment.created.key";

    private final String queueName1 = "payment.delivered.queue";
    private final String exchangeName1 = "payment.delivered.exchange";
    private final String routingKey1 = "payment.delivered.key";


    @Bean
    public Queue paymentCreatedQueue(){
        return QueueBuilder.durable(queueName).build();
    }

    @Bean
    public DirectExchange paymentCreatedExchange(){
        return new DirectExchange(exchangeName);
    }

    @Bean
    public Binding paymentCreatedBinding(){
        return BindingBuilder
                .bind(paymentCreatedQueue())
                .to(paymentCreatedExchange())
                .with(routingKey);
    }


    @Bean
    public Queue paymentDeliveredQueue(){
        return QueueBuilder.durable(queueName1).build();
    }

    @Bean
    public DirectExchange paymentDeliveredExchange(){
        return new DirectExchange(exchangeName1);
    }

    @Bean
    public Binding paymentDeliveredBinding(){
        return BindingBuilder
                .bind(paymentDeliveredQueue())
                .to(paymentDeliveredExchange())
                .with(routingKey1);
    }
}
