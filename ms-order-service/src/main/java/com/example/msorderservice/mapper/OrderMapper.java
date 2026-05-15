package com.example.msorderservice.mapper;

import com.example.msorderservice.client.dto.CourierStatus;
import com.example.msorderservice.dao.entity.OrderEntity;
import com.example.msorderservice.dto.OrderRequestDto;
import com.example.msorderservice.dto.OrderResponseDto;

public class OrderMapper {

    public static OrderEntity mapToOrderEntity(OrderRequestDto orderRequestDto){
        OrderEntity orderEntity = new OrderEntity();
        orderEntity.setPickUpAddress(orderRequestDto.getPickupAddress());
        orderEntity.setDeliveryAddress(orderRequestDto.getDeliveryAddress());
        return orderEntity;
    }

    public static OrderResponseDto mapToOrderResponse(OrderEntity orderEntity){
        return OrderResponseDto.builder()
                .id(orderEntity.getId())
                .pickUpAddress(orderEntity.getPickUpAddress())
                .deliveryAddress(orderEntity.getDeliveryAddress())
                .price(orderEntity.getPrice())
                .courierId(orderEntity.getCourierId())
                .status(orderEntity.getStatus())
                .build();
    }
}
