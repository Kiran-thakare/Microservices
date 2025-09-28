package com.model;

import java.time.LocalDateTime;

import com.dto.OrderStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "order_table")
public class Order {

	@Id
	private Integer orderId;
	private Integer customerId;
	private LocalDateTime orderDate;
	private Double totalPrice;
	private OrderStatus status;

}
