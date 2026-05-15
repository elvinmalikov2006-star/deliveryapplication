package com.example.msorderservice.dto;

import com.example.msorderservice.client.dto.CourierStatus;
import com.example.msorderservice.enums.OrderStatus;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderResponseDto {
    private Long id;
    private String pickUpAddress;
    private String deliveryAddress;
    private Long courierId;
    private Double price;
    private OrderStatus status;
}
