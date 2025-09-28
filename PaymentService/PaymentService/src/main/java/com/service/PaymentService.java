package com.service;

import com.dto.PaymentRequestDto;
import com.dto.PaymentResponseDto;
import com.dto.PaymentStatus;
import com.model.Payment;
import com.repo.PaymentRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@Slf4j
@Service
public class PaymentService {

    private PaymentRepo repo;
    private OrderClient orderClient;

    public PaymentService(PaymentRepo repo, OrderClient orderClient) {
        this.repo = repo;
        this.orderClient = orderClient;
    }

    public PaymentResponseDto processPayment(PaymentRequestDto dto) {

        int genratePaymentId = genratePaymentId();

        // Create a new payment record
        Payment payment = new Payment();
        payment.setPaymentId(genratePaymentId);
        payment.setOrderId(dto.getOrderId());
        payment.setCustomerId(dto.getCustomerId());
        payment.setAmount(dto.getAmount());
        payment.setPaymentDate(LocalDateTime.now());

        boolean paymentSuccess=new Random().nextBoolean();

        if(paymentSuccess){
            payment.setStatus(PaymentStatus.COMPLETED);
            payment.setTransactionId(UUID.randomUUID().toString());
            orderClient.updateOrderStatus(dto.getOrderId(),"CONFIRMED");
        }else {
            payment.setStatus(PaymentStatus.FAILED);
            payment.setTransactionId("N/A");
            orderClient.updateOrderStatus(dto.getOrderId(),"CANCELLED");
        }

        repo.save(payment);
        PaymentResponseDto responseDto=new PaymentResponseDto();
        responseDto.setCustomerId(payment.getCustomerId());
        responseDto.setPaymentId(payment.getPaymentId());
        responseDto.setOrderId(payment.getOrderId());
        responseDto.setPaymentStatus(payment.getStatus());
        responseDto.setPaymentDate(payment.getPaymentDate().toString());
        responseDto.setAmount(payment.getAmount());
        responseDto.setTransaction(payment.getTransactionId());
        return responseDto;
    }

    public PaymentResponseDto getPaymetByOrderId(Integer orderId) {
        Payment payment =repo.findByOrderId(orderId);
        PaymentResponseDto responseDto=new PaymentResponseDto();
        responseDto.setCustomerId(payment.getCustomerId());
        responseDto.setOrderId(payment.getOrderId());
        responseDto.setPaymentId(payment.getPaymentId());
        responseDto.setPaymentStatus(payment.getStatus());
        responseDto.setPaymentDate(payment.getPaymentDate().toString());
        responseDto.setAmount(payment.getAmount());
        responseDto.setTransaction(payment.getTransactionId());
        return responseDto;

    }

    public int genratePaymentId() {
        return new Random().nextInt(1000000,9999999);
    }


    public List<PaymentResponseDto> allPayemtDetails(){
        List<Payment> all = repo.findAll();
        List<PaymentResponseDto> listOfPayment = new java.util.ArrayList<>();
        for (Payment payment : all) {
            PaymentResponseDto responseDto=new PaymentResponseDto();
            responseDto.setCustomerId(payment.getCustomerId());
            responseDto.setOrderId(payment.getOrderId());
            responseDto.setPaymentId(payment.getPaymentId());
            responseDto.setPaymentStatus(payment.getStatus());
            responseDto.setPaymentDate(payment.getPaymentDate().toString());
            responseDto.setAmount(payment.getAmount());
            responseDto.setTransaction(payment.getTransactionId());
            listOfPayment.add(responseDto);
        }

        return listOfPayment;

    }

}
