package com.example.mscourierservice.dto;

import com.example.mscourierservice.enums.CourierStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CourierResponseDto {
    private Long id;
    private String name;
    private CourierStatus status;
}
