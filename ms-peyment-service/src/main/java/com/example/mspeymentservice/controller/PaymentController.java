package com.example.mspeymentservice.controller;

import com.example.mspeymentservice.dto.BalanceResponseDto;
import com.example.mspeymentservice.dto.PaymentResponseDto;
import com.example.mspeymentservice.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    @GetMapping("/{courierId}/balance")
    public BalanceResponseDto getBalanceByCourierId(@PathVariable Long courierId){
        return paymentService.getBalanceByCourierId(courierId);
    }

    @GetMapping("/{courierId}/history")
    public List<PaymentResponseDto> getHistory(@PathVariable Long courierId){
        return paymentService.getHistory(courierId);
    }

    @GetMapping("/TurnOver")
    public Double getTotalTurnOver(){
        return paymentService.getTotalTurnOver();
    }
}
