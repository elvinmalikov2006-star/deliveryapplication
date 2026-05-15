package com.example.mscourierservice.queue.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderDelivery {
    private Long courierId;
    private Long orderId;
    private Double price;
}
