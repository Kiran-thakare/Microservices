package com.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.model.Order;
import com.model.OrderItem;

public interface OrderItemRepo extends JpaRepository<OrderItem, Integer> {

	List<OrderItem> findByOrderId(Integer orderId);

}
