package com.example.mscourierservice.controller;

import com.example.mscourierservice.dto.CourierRequestDto;
import com.example.mscourierservice.dto.CourierResponseDto;
import com.example.mscourierservice.service.CourierService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/couriers")
@RequiredArgsConstructor
public class CourierController {

    private final CourierService courierService;

    @GetMapping
    public List<CourierResponseDto> getAll(){
        return courierService.getAll();
    }

    @GetMapping("/available")
    public List<CourierResponseDto> getAvailableCouriers(){
        return courierService.getAvailableCouriers();
    }

    @GetMapping("/{id}")
    public CourierResponseDto getCourierById(@PathVariable Long id){
        return courierService.getCourierById(id);
    }

    @PostMapping
    @ResponseStatus(CREATED)
    public void addNewCourier(@RequestBody CourierRequestDto courierRequestDto){
        courierService.addNewCourier(courierRequestDto);
    }
}
