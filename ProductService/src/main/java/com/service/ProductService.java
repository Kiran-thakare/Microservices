package com.service;

import java.util.List;

import com.dto.ProductRequestDto;
import com.dto.ProductResponseDto;

public interface ProductService {

	ProductResponseDto createProduct(ProductRequestDto dto);

	List<ProductResponseDto> allProduct();

	ProductResponseDto getProductById(Integer id);

	Boolean deleteProductById(Integer id);
	
	ProductResponseDto updateStock(Integer productId,Integer stockQInteger);
}
