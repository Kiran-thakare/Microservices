package com.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponseDto {

	private Integer id;

	private String productName;

	private String description;

	private Double price;

	private Integer stockQuantity;

	private Boolean inStock;

	private LocalDateTime createdAt;

	private LocalDateTime updatedAt;

	private String category;
}
