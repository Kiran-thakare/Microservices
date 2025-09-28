package com.controller;

import com.service.PaymentService;
import com.dto.PaymentRequestDto;
import com.dto.PaymentResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    private PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> proccessPayment(@RequestBody PaymentRequestDto dto){

        PaymentResponseDto responseDto = service.processPayment(dto);
        return  new ResponseEntity<>(responseDto, HttpStatus.CREATED);

    }
    @GetMapping("/order/{orderId}")
    public ResponseEntity<?> getPaymentDetails(@PathVariable Integer orderId){
        PaymentResponseDto responseDto=service.getPaymetByOrderId(orderId);
        if(ObjectUtils.isEmpty(responseDto)){
            return new ResponseEntity<>("Not Found Payment For This OrderId"+orderId,HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(responseDto,HttpStatus.FOUND);
    }

    @GetMapping
    public ResponseEntity<?> allPayments(){
        return new ResponseEntity<>(service.allPayemtDetails(),HttpStatus.FOUND);
    }
}
