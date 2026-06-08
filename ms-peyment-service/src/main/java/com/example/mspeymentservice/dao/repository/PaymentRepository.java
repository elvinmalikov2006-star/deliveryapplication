package com.example.mspeymentservice.dao.repository;

import com.example.mspeymentservice.dao.entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<PaymentEntity, Long> {
    List<PaymentEntity> getPaymentEntityByCourierId(Long courierId);

    PaymentEntity findByOrderId(Long orderId);
}
