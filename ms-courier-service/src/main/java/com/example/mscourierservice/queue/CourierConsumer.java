package com.example.mscourierservice.queue;

import com.example.mscourierservice.dao.entity.CourierEntity;
import com.example.mscourierservice.dao.repository.CourierRepository;
import com.example.mscourierservice.queue.dto.OrderAssigned;
import com.example.mscourierservice.queue.dto.OrderDelivered;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import static com.example.mscourierservice.enums.CourierStatus.BUSY;
import static com.example.mscourierservice.enums.CourierStatus.FREE;

@Component
@RequiredArgsConstructor
@Slf4j
public class CourierConsumer {

    private final CourierRepository courierRepository;
    private final ObjectMapper objectMapper;

    @RabbitListener(queues = "courier.assigned.queue")
    public void handleOrderAssigned(String message){
        log.info("handleOrderAssigned.start message: {}", message);
        OrderAssigned orderAssigned = objectMapper.readValue(message, OrderAssigned.class);
        CourierEntity courierEntity = courierRepository.findById(orderAssigned.getCourierId()).orElseThrow();
        courierEntity.setStatus(BUSY);
        courierRepository.save(courierEntity);
        log.info("handleOrderAssigned.end message: {}", message);
    }

    @RabbitListener(queues = "courier.delivered.queue")
    public void handleOrderDelivered(String message){
        log.info("handleOrderDelivery.start message: {}", message);
        OrderDelivered orderDelivery = objectMapper.readValue(message, OrderDelivered.class);
        CourierEntity courierEntity = courierRepository.findById(orderDelivery.getCourierId()).orElseThrow();
        courierEntity.setStatus(FREE);
        courierRepository.save(courierEntity);
        log.info("handleOrderDelivery.end message: {}", message);
    }
}
