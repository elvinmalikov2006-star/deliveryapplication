package com.example.msorderservice.service;

import com.example.msorderservice.Rabbit.OrderAssigned;
import com.example.msorderservice.Rabbit.OrderDelivery;
import com.example.msorderservice.client.CourierClient;
import com.example.msorderservice.client.dto.CourierResponseDto;
import com.example.msorderservice.dao.entity.OrderEntity;
import com.example.msorderservice.dao.repository.OrderRepository;
import com.example.msorderservice.dto.OrderRequestDto;
import com.example.msorderservice.dto.OrderResponseDto;
import com.example.msorderservice.exception.MustBePickUpFirstException;
import com.example.msorderservice.exception.NoAvailableCourierException;
import com.example.msorderservice.exception.NotBePickUpException;
import com.example.msorderservice.exception.OrderNotFoundException;
import com.example.msorderservice.mapper.OrderMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Optional;

import static com.example.msorderservice.enums.OrderStatus.*;
import static com.example.msorderservice.mapper.OrderMapper.mapToOrderEntity;
import static com.example.msorderservice.mapper.OrderMapper.mapToOrderResponse;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;
    private final CourierClient courierClient;
    private final AmqpTemplate amqpTemplate;
    private final ObjectMapper objectMapper;
    private final String queueName = "courier.assigned.queue";
    private final String queueName1 = "courier.delivery.queue";

    public void createNewOrder(OrderRequestDto orderRequestDto){
        log.info("createNewOrder.start");
        List<CourierResponseDto> couriers = courierClient.getAvailableCouriers();
        if (couriers.isEmpty()){
            throw new NoAvailableCourierException("No available courier");
        }
        CourierResponseDto courierResponseDto = couriers.get(0);
        OrderEntity orderEntity = mapToOrderEntity(orderRequestDto);
        orderEntity.setCourierId(courierResponseDto.getId());
        orderEntity.setPrice(10.0);
        orderEntity.setStatus(ASSIGNED);

        OrderEntity savedOrder = orderRepository.save(orderEntity);

        OrderAssigned orderAssigned = new OrderAssigned();
        orderAssigned.setOrderId(savedOrder.getId());
        orderAssigned.setCourierId(savedOrder.getCourierId());

        amqpTemplate.convertAndSend(queueName, objectMapper.writeValueAsString(orderAssigned));
        log.info("createNewOrder.end");
    }

    public List<OrderResponseDto> getAll(){
        return orderRepository.findAll().stream()
                .map(OrderMapper::mapToOrderResponse)
                .toList();
    }

    public OrderResponseDto getOrderById(Long id){
        Optional<OrderEntity> optionalOrderEntity = orderRepository.findById(id);
        if (optionalOrderEntity.isEmpty()){
            throw new OrderNotFoundException("Order not found");
        }
        OrderEntity orderEntity = optionalOrderEntity.get();
        return mapToOrderResponse(orderEntity);
    }

    public void pickUpOrder(Long id){
        OrderEntity orderEntity = orderRepository.findById(id).orElseThrow();

        if (orderEntity.getStatus() != ASSIGNED){
            throw new NotBePickUpException("Order can not be pick up");
        }
        orderEntity.setStatus(PICK_UP);
        orderRepository.save(orderEntity);
    }

    public void deliveryOrder(Long id){
        log.info("deliveryOrder.start");
        OrderEntity orderEntity = orderRepository.findById(id).orElseThrow();

        if (orderEntity.getStatus() != PICK_UP){
            throw new MustBePickUpFirstException("Order must be pick up first");
        }
        orderEntity.setStatus(DELIVERED);
        OrderEntity savedOrder = orderRepository.save(orderEntity);

        OrderDelivery orderDelivery = new OrderDelivery();
        orderDelivery.setOrderId(savedOrder.getId());
        orderDelivery.setCourierId(savedOrder.getCourierId());
        orderDelivery.setPrice(savedOrder.getPrice());

        amqpTemplate.convertAndSend(queueName1, objectMapper.writeValueAsString(orderDelivery));
        log.info("deliveryOrder.end");
    }

    public List<CourierResponseDto> getAvailableCouriers(){
        return courierClient.getAvailableCouriers();
    }
}
