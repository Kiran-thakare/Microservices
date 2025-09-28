package com.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.model.OrderItem;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderResponseDto {

	private Integer orderId;
	private Integer customerId;
	private LocalDateTime orderDate;
	private Double totalAmount;
	private OrderStatus status;
	private List<OrderItem> items;
}
