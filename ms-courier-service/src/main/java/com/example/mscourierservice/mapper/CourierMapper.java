package com.example.mscourierservice.mapper;

import com.example.mscourierservice.dto.CourierRequestDto;
import com.example.mscourierservice.dto.CourierResponseDto;
import com.example.mscourierservice.dao.entity.CourierEntity;

public class CourierMapper {

    public static CourierResponseDto mapToEntityToResponse(CourierEntity courierEntity){
        return CourierResponseDto.builder()
                .id(courierEntity.getId())
                .name(courierEntity.getName())
                .status(courierEntity.getStatus())
                .build();
    }

    public static CourierEntity mapToRequestToEntity(CourierRequestDto courierRequestDto){
        CourierEntity courierEntity = new CourierEntity();
        courierEntity.setName(courierRequestDto.getName());
        return courierEntity;
    }
}
