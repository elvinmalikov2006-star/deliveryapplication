package com.example.msorderservice.client;

import com.example.msorderservice.client.dto.CourierResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "ms-courier-service", url = "http://localhost:8080/couriers/available")
public interface CourierClient {
    @GetMapping
    List<CourierResponseDto> getAvailableCouriers();
}
