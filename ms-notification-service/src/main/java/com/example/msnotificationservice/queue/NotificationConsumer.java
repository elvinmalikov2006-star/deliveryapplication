package com.example.msnotificationservice.queue;

import com.example.msnotificationservice.queue.dto.OrderAssigned;
import com.example.msnotificationservice.queue.dto.OrderCreated;
import com.example.msnotificationservice.queue.dto.OrderDelivered;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationConsumer {

    private final ObjectMapper objectMapper;

    @RabbitListener(queues = "notification.created.queue")
    public void handleOrderCreated(String message){
        OrderCreated orderCreated = objectMapper.readValue(message, OrderCreated.class);
        log.info(
                "Order created. OrderId: {}, CourierId: {}",
                orderCreated.getOrderId(),
                orderCreated.getCourierId()
        );
    }

    @RabbitListener(queues = "notification.assigned.queue")
    public void handleOrderAssigned(String message){
        OrderAssigned orderAssigned = objectMapper.readValue(message, OrderAssigned.class);
        log.info(
                "Courier assigned. OrderId: {}, CourierId: {}",
                orderAssigned.getOrderId(),
                orderAssigned.getCourierId()
        );
    }

    @RabbitListener(queues = "notification.delivered.queue")
    public void handleOrderDelivered(String message){
        OrderDelivered orderDelivered = objectMapper.readValue(message, OrderDelivered.class);
        log.info(
                "Order delivered. OrderId: {}, CourierId: {}",
                orderDelivered.getOrderId(),
                orderDelivered.getCourierId()
        );
    }
}
