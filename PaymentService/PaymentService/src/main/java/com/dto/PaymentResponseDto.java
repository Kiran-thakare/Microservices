package com.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentResponseDto {

    private Integer paymentId;
    private Integer orderId;
    private Integer customerId;
    private Double amount;
    private String paymentDate;
    private PaymentStatus paymentStatus;
    private String transaction;
}
