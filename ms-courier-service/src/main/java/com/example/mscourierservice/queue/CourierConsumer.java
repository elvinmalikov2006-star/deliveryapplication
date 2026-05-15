package com.example.mscourierservice.queue;

import com.example.mscourierservice.dao.entity.CourierEntity;
import com.example.mscourierservice.dao.repository.CourierRepository;
import com.example.mscourierservice.queue.dto.OrderAssigned;
import com.example.mscourierservice.queue.dto.OrderDelivery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import static com.example.mscourierservice.enums.CourierStatus.BUSY;
import static com.example.mscourierservice.enums.CourierStatus.FREE;

@Component
@RequiredArgsConstructor
@Slf4j
public class CourierConsumer {

    private final CourierRepository courierRepository;

    @RabbitListener(queues = "courier.queue")
    public void handleOrderAssigned(OrderAssigned orderAssigned){
        log.info("handleOrderAssigned.start");
        CourierEntity courierEntity = courierRepository.findById(orderAssigned.getCourierId()).orElseThrow();
        courierEntity.setStatus(BUSY);
        courierRepository.save(courierEntity);
        log.info("handleOrderAssigned.end");
    }

    @RabbitListener(queues = "courier.queue")
    public void handleOrderDelivery(OrderDelivery orderDelivery){
        log.info("handleOrderDelivery.start");
        CourierEntity courierEntity = courierRepository.findById(orderDelivery.getCourierId()).orElseThrow();
        courierEntity.setStatus(FREE);
        courierRepository.save(courierEntity);
        log.info("handleOrderDelivery.end");
    }
}
