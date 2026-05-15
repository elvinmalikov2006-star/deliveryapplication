package com.example.mscourierservice.service;

import com.example.mscourierservice.dto.CourierRequestDto;
import com.example.mscourierservice.dao.entity.CourierEntity;
import com.example.mscourierservice.dto.CourierResponseDto;
import com.example.mscourierservice.dao.repository.CourierRepository;
import com.example.mscourierservice.exception.CourierNotFoundException;
import com.example.mscourierservice.mapper.CourierMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static com.example.mscourierservice.enums.CourierStatus.FREE;
import static com.example.mscourierservice.mapper.CourierMapper.mapToEntityToRequest;
import static com.example.mscourierservice.mapper.CourierMapper.mapToEntityToResponse;

@Service
@RequiredArgsConstructor
public class CourierService {

    private final CourierRepository courierRepository;

    public List<CourierResponseDto> getAll(){
        return courierRepository.findAll()
                .stream()
                .map(CourierMapper::mapToEntityToResponse)
                .toList();
    }

    public CourierResponseDto getCourierById(Long id){
        Optional<CourierEntity> optionalCourier = courierRepository.findById(id);
        if(optionalCourier.isEmpty()){
            throw new CourierNotFoundException("Courier not found");
        }
        CourierEntity courierEntity = optionalCourier.get();
        return mapToEntityToResponse(courierEntity);
    }

    public List<CourierResponseDto> getCourierByStatus(){
        return courierRepository.findCourierEntityByStatus(FREE)
                .stream()
                .map(CourierMapper::mapToEntityToResponse)
                .toList();
    }

    public void addNewCourier(CourierRequestDto courierRequestDto){
        courierRepository.save(mapToEntityToRequest(courierRequestDto));
    }
}
