package com.dto;

import lombok.*;


public class OrderStatusUpdateRequestDTO {

    private Integer orderId;
    private String status;

    public OrderStatusUpdateRequestDTO() {
    }
    public OrderStatusUpdateRequestDTO(Integer orderId, String status) {
        this.orderId = orderId;
        this.status = status;
    }
    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }
    public Integer getOrderId() {
        return orderId;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getStatus() {
        return status;
    }
  }
