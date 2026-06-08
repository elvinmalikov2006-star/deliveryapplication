package com.example.msorderservice.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequestDto {
    @NotBlank(message = "Pickup address can not be empty")
    private String pickupAddress;
    @NotBlank(message = "Delivery address can not be empty")
    private String deliveryAddress;
}
