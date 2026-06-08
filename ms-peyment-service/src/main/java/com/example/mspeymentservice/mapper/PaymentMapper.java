package com.example.mspeymentservice.mapper;

import com.example.mspeymentservice.dao.entity.PaymentEntity;
import com.example.mspeymentservice.dto.PaymentResponseDto;

public class PaymentMapper {

    public static PaymentResponseDto mapToPaymentRequest(PaymentEntity paymentEntity){
        PaymentResponseDto paymentRequestDto = new PaymentResponseDto();
        paymentRequestDto.setOrderId(paymentEntity.getOrderId());
        paymentRequestDto.setAmount(paymentEntity.getAmount());
        return paymentRequestDto;
    }
}
