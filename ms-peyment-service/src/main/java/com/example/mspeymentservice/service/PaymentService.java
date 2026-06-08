package com.example.mspeymentservice.service;

import com.example.mspeymentservice.dao.entity.PaymentEntity;
import com.example.mspeymentservice.dao.repository.PaymentRepository;
import com.example.mspeymentservice.dto.PaymentResponseDto;
import com.example.mspeymentservice.dto.BalanceResponseDto;
import com.example.mspeymentservice.exceptions.PaymentRecordNotFoundException;
import com.example.mspeymentservice.mapper.PaymentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public BalanceResponseDto getBalanceByCourierId(Long courierId){
        List<PaymentEntity> paymentEntity = paymentRepository.getPaymentEntityByCourierId(courierId);
        if (paymentEntity.isEmpty()){
            throw new PaymentRecordNotFoundException("Payment record not found");
        }
        double totalBalance = 0;
        for (PaymentEntity payment : paymentEntity){
            totalBalance += payment.getAmount();
        }
        BalanceResponseDto balanceResponseDto = new BalanceResponseDto();
        balanceResponseDto.setBalance(totalBalance);
        return balanceResponseDto;
    }

    public List<PaymentResponseDto> getHistory(Long courierId){
        List<PaymentEntity> paymentEntity = paymentRepository.getPaymentEntityByCourierId(courierId);
        if (paymentEntity.isEmpty()){
            throw new PaymentRecordNotFoundException("Payment record not found");
        }

        List<PaymentResponseDto> responseDtoList = new ArrayList<>();

        for (PaymentEntity payment : paymentEntity){
            PaymentResponseDto paymentResponseDto = PaymentMapper.mapToPaymentRequest(payment);
            responseDtoList.add(paymentResponseDto);
        }
        return responseDtoList;
    }

    public Double getTotalTurnOver(){
        List<PaymentEntity> paymentEntityList = paymentRepository.findAll();
        double total = 0;
        for (PaymentEntity payment: paymentEntityList){
            total += payment.getAmount();
        }
        return total;
    }
}
