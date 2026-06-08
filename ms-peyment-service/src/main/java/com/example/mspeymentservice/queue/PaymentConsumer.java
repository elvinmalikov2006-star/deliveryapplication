package com.example.mspeymentservice.queue;

import com.example.mspeymentservice.dao.entity.PaymentEntity;
import com.example.mspeymentservice.dao.repository.PaymentRepository;
import com.example.mspeymentservice.queue.dto.OrderCreated;
import com.example.mspeymentservice.queue.dto.OrderDelivered;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import static com.example.mspeymentservice.enums.PaymentStatus.COMPLETED;
import static com.example.mspeymentservice.enums.PaymentStatus.PENDING;

@Component
@RequiredArgsConstructor
@Slf4j
public class PaymentConsumer {

    private final PaymentRepository paymentRepository;
    private final ObjectMapper objectMapper;

    @RabbitListener(queues = "payment.created.queue")
    public void handleOrderCreated(String message){
        log.info("handleOrderCreated.start message: {}", message);
        OrderCreated orderCreated = objectMapper.readValue(message, OrderCreated.class);
        PaymentEntity payment = new PaymentEntity();
        payment.setCourierId(orderCreated.getCourierId());
        payment.setOrderId(orderCreated.getOrderId());
        payment.setAmount(0.0);
        payment.setStatus(PENDING);
        paymentRepository.save(payment);
        log.info("handleOrderCreated.end message: {}", message);
    }

    @RabbitListener(queues = "payment.delivered.queue")
    public void handleOrderDelivered(String message){
        log.info("handleOrderDelivered.start message: {}", message);
        OrderDelivered orderDelivered = objectMapper.readValue(message, OrderDelivered.class);
        PaymentEntity payment = paymentRepository.findByOrderId(orderDelivered.getOrderId());
        double earning = orderDelivered.getPrice() * 0.8;
        payment.setAmount(earning);
        payment.setStatus(COMPLETED);
        paymentRepository.save(payment);
        log.info("handleOrderDelivered.end message: {}", message);
    }
}
