package com.example.msnotificationservice.queue.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderDelivered {
    private Long courierId;
    private Long orderId;
    private Double price;
}
