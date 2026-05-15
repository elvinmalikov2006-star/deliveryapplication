package com.example.mscourierservice.mapper;

import com.example.mscourierservice.dto.CourierRequestDto;
import com.example.mscourierservice.dto.CourierResponseDto;
import com.example.mscourierservice.dao.entity.CourierEntity;

public class CourierMapper {

    public static CourierResponseDto mapToEntityToResponse(CourierEntity courierEntity){
        CourierResponseDto courierResponseDto = new CourierResponseDto();
        courierResponseDto.setId(courierEntity.getId());
        courierResponseDto.setName(courierEntity.getName());
        courierResponseDto.setStatus(courierEntity.getStatus());
        return courierResponseDto;
    }

    public static CourierEntity mapToEntityToRequest(CourierRequestDto courierRequestDto){
        CourierEntity courierEntity = new CourierEntity();
        courierEntity.setName(courierRequestDto.getName());
        courierEntity.setStatus(courierRequestDto.getStatus());
        return courierEntity;
    }
}
