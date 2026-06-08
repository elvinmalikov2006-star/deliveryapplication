package com.example.msorderservice.controller;

import com.example.msorderservice.client.dto.CourierResponseDto;
import com.example.msorderservice.dto.OrderRequestDto;
import com.example.msorderservice.dto.OrderResponseDto;
import com.example.msorderservice.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @ResponseStatus(CREATED)
    public void createdNewOrder(@Valid @RequestBody OrderRequestDto orderRequestDto){
        orderService.createNewOrder(orderRequestDto);
    }

    @GetMapping
    public List<OrderResponseDto> getAll(){
        return orderService.getAll();
    }

    @GetMapping("/{id}")
    public OrderResponseDto getOrderById(@PathVariable Long id){
        return orderService.getOrderById(id);
    }

    @PatchMapping("/pickup/{id}")
    public void pickUpOrder(@PathVariable Long id){
        orderService.pickUpOrder(id);
    }

    @PatchMapping("/delivery/{id}")
    public void deliveryOrder(@PathVariable Long id){
        orderService.deliveryOrder(id);
    }

    @GetMapping("/available")
    public List<CourierResponseDto> getAvailableCouriers(){
        return orderService.getAvailableCouriers();
    }
}
