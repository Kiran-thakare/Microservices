package com.dto;

import java.util.List;

import com.model.Product;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CategoryResponseDto {
	private Integer catid;
	private String categoryName;
	private String description;
	private List<Product> products;
}
