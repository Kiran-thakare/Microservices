package com.dto;

import java.time.LocalDateTime;

import com.model.Category;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequestDto {

	private Integer id;

	private String productName;

	private String description;

	private Double price;

	private Integer stockQuantity;
	
	private Integer categoryId;

}
