package com.example.mscourierservice.dto;

import com.example.mscourierservice.enums.CourierStatus;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CourierResponseDto {
    private Long id;
    private String name;
    private CourierStatus status;
}
