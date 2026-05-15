package com.example.mscourierservice.dao.repository;

import com.example.mscourierservice.dao.entity.CourierEntity;
import com.example.mscourierservice.dto.CourierResponseDto;
import com.example.mscourierservice.enums.CourierStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourierRepository extends JpaRepository<CourierEntity, Long> {
    List<CourierEntity> findCourierEntityByStatus(CourierStatus status);

    Long id(Long id);
}
