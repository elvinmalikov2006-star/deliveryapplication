package com.example.msorderservice.controller;

import com.example.msorderservice.client.CourierClient;
import com.example.msorderservice.client.dto.CourierResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orders/couriers")
public class CourierController {

    private final CourierClient courierClient;

    @GetMapping
    public List<CourierResponseDto> getCourierByStatus(){
        return courierClient.getCourierByStatus();
    }
}
