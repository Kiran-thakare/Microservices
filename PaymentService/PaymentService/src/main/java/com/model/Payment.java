package com.model;

import com.dto.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "payments")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Payment {
    @Id
    private Integer paymentId;
    private Integer orderId;
    private Integer customerId;
    private Double amount;
    private LocalDateTime paymentDate;
    private PaymentStatus status;
    private String transactionId;


}
