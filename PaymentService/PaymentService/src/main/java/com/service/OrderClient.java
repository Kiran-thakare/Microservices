package com.service;

import com.dto.OrderStatusUpdateRequestDTO;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class OrderClient {

    private  final RestTemplate template;

    public OrderClient(RestTemplateBuilder template) {
        this.template = template.build();
    }

    public String updateOrderStatus(Integer orderId, String status) {
        String url = "http://localhost:8082/orders/"+orderId+"/status?status=" + status;
        OrderStatusUpdateRequestDTO request = new OrderStatusUpdateRequestDTO(orderId, status);
        return template.patchForObject(url, request, String.class);
    }

}
