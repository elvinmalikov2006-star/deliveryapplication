package com.example.msorderservice.dao.entity;

import com.example.msorderservice.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class OrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String pickUpAddress;
    private String deliveryAddress;
    private Double price;
    private Long courierId;
    private LocalDate createdAt;
    @Enumerated(EnumType.STRING)
    private OrderStatus status;
}
