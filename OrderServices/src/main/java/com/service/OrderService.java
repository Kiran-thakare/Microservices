package com.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.dto.OrderItemRequestDto;
import com.dto.OrderRequestDto;
import com.dto.OrderResponseDto;
import com.dto.OrderStatus;
import com.dto.ProductResponseDto;
import com.model.Order;
import com.model.OrderItem;
import com.repo.OrderItemRepo;
import com.repo.OrderRepo;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OrderService {

	private OrderRepo orderRepo;
	private OrderItemRepo itemRepo;
	private ProductClient client;

	public OrderService(OrderRepo orderRepo, OrderItemRepo itemRepo, ProductClient client) {
		super();
		this.orderRepo = orderRepo;
		this.itemRepo = itemRepo;
		this.client = client;
	}

	public OrderResponseDto placeOrder(OrderRequestDto dto) {

		int genrateOrderId = genrateOrderId();
		int genrateOrderItemId = genrateOrderItemId();

		Double totalAmount = 0.0;

		List<OrderItem> orderItems = new ArrayList<>();

		for (OrderItemRequestDto itemDto : dto.getItems()) {
			System.out.println(itemDto.getProductId());
			ProductResponseDto product = client.getProductName(itemDto.getProductId());
			System.out.println(product.getStockQuantity());
			if (product.getStockQuantity() < itemDto.getQuantity()) {
				throw new RuntimeException("Insufficient Stock for Product:===>" + product.getProductName());
			}

			int newStock = product.getStockQuantity() - itemDto.getQuantity();
			client.updateStock(itemDto.getProductId(), newStock);

			double itemTotal = itemDto.getQuantity() * product.getPrice();
			totalAmount += itemTotal;

			OrderItem item = new OrderItem(genrateOrderItemId, genrateOrderId, itemDto.getProductId(),
					itemDto.getQuantity(), product.getPrice());
			orderItems.add(item);
		}
		Order order = new Order(genrateOrderId, dto.getCustomerId(), LocalDateTime.now(), totalAmount,
				OrderStatus.PENDING);
		orderRepo.save(order);
		itemRepo.saveAll(orderItems);
		return new OrderResponseDto(order.getOrderId(), order.getCustomerId(), order.getOrderDate(), totalAmount,
				order.getStatus(), orderItems);
	}

	public OrderResponseDto getOrderById(Integer orderId) {
		Order order = orderRepo.findById(orderId).orElseThrow();
		List<OrderItem> byOrderId = itemRepo.findByOrderId(orderId);
		return new OrderResponseDto(order.getOrderId(), order.getCustomerId(), order.getOrderDate(),
				order.getTotalPrice(), order.getStatus(), byOrderId);
	}

	public List<OrderResponseDto> getOrderByCustomerId(Integer customerId) {
		List<Order> orders = orderRepo.findByCustomerId(customerId);
		List<OrderResponseDto> responseDtos = new ArrayList<>();
		for (Order order : orders) {

			List<OrderItem> byOrderId = itemRepo.findByOrderId(order.getOrderId());
			responseDtos.add(new OrderResponseDto(order.getOrderId(), order.getCustomerId(), order.getOrderDate(),
					order.getTotalPrice(), order.getStatus(), byOrderId));
		}
		return responseDtos;
	}

	public void updateOrderStatus(Integer orderId, OrderStatus status) {
		Order order = orderRepo.findById(orderId).orElseThrow();
		System.out.println(order);
		order.setStatus(status);
		orderRepo.save(order);
	}

	private int genrateOrderId() {
		return new Random().nextInt(100000, 999999);
	}

	private int genrateOrderItemId() {
		return new Random().nextInt(1000000, 9999999);
	}

	public List<OrderResponseDto> allOrders() {
		List<Order> all = orderRepo.findAll();

		List<OrderResponseDto> dtos = new ArrayList<>();

		for (Order o : all) {
			OrderResponseDto dto = new OrderResponseDto();
			dto.setOrderId(o.getOrderId());
			dto.setOrderDate(o.getOrderDate());
			dto.setStatus(o.getStatus());
			dto.setCustomerId(o.getCustomerId());
			dto.setTotalAmount(o.getTotalPrice());
			dtos.add(dto);
		}

		return dtos;

	}

}
