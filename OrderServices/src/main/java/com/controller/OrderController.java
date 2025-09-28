package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dto.OrderRequestDto;
import com.dto.OrderResponseDto;
import com.dto.OrderStatus;
import com.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

	@Autowired
	OrderService service;

	@GetMapping
	public ResponseEntity<?> getAllOrders() {
		List<OrderResponseDto> allOrders = service.allOrders();
		return new ResponseEntity<>(allOrders, HttpStatus.OK);
	}

	@PostMapping
	public ResponseEntity<?> createOrder(@RequestBody OrderRequestDto dto) {
		OrderResponseDto placeOrder = service.placeOrder(dto);
		return new ResponseEntity<>(placeOrder, HttpStatus.CREATED);
	}

	@GetMapping("/orderId/{orderId}")
	public ResponseEntity<?> getOrderById(@PathVariable Integer orderId) {
		OrderResponseDto placeOrder = service.getOrderById(orderId);
		return new ResponseEntity<>(placeOrder, HttpStatus.OK);
	}

	@GetMapping("/customerId/{customerId}")
	public ResponseEntity<?> getOrderByCustomerId(@PathVariable Integer customerId) {

		List<OrderResponseDto> orderByCustomerId = service.getOrderByCustomerId(customerId);
		return new ResponseEntity<>(orderByCustomerId, HttpStatus.OK);
	}

	@PatchMapping("/{orderId}/status")
	public ResponseEntity<?> updateOrderStatus(@PathVariable Integer orderId, @RequestParam String status) {

		OrderStatus orderStatus;
		try {
			orderStatus = OrderStatus.valueOf(status.toUpperCase());
		} catch (IllegalArgumentException e) {
			return new ResponseEntity<>("Invalid status value: " + status, HttpStatus.BAD_REQUEST);
		}

		service.updateOrderStatus(orderId, orderStatus);
		return new ResponseEntity<>("Order Successfully Updated: " + orderStatus, HttpStatus.OK);
	}

}
