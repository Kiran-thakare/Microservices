package com.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.dto.ProductRequestDto;
import com.dto.ProductResponseDto;
import com.model.Category;
import com.model.Product;
import com.repo.CategoryRepo;
import com.repo.ProductRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

	private final ProductRepo repo;

	private final CategoryRepo categoryRepo;

	private final ModelMapper mapper;

	@Override
	public ProductResponseDto createProduct(ProductRequestDto dto) {
		Category category = categoryRepo.findById(dto.getCategoryId()).orElseThrow();
		Product product = new Product();
		product.setProductName(dto.getProductName());
		product.setPrice(dto.getPrice());
		product.setDescription(dto.getDescription());
		product.setCategory(category);
		product.setStockQuantity(dto.getStockQuantity());
		Product save = repo.save(product);
		ProductResponseDto requestDto = mapper.map(save, ProductResponseDto.class);
		return requestDto;
	}

	@Override
	public List<ProductResponseDto> allProduct() {
		List<Product> all = repo.findAll();
		List<ProductResponseDto> collect = all.stream().map(e -> mapper.map(e, ProductResponseDto.class))
				.collect(Collectors.toList());
		return collect;
	}

	@Override
	public ProductResponseDto getProductById(Integer id) {
		Product product = repo.findById(id).orElseThrow();
		ProductResponseDto dto = mapper.map(product, ProductResponseDto.class);
		return dto;
	}

	@Override
	public Boolean deleteProductById(Integer id) {

		if (repo.existsById(id)) {
			repo.deleteById(id);
			return true;
		}
		return false;
	}

	@Override
	public ProductResponseDto updateStock(Integer productId, Integer stockChange) {
		Product product = repo.findById(productId)
				.orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));

		int newStock = product.getStockQuantity() + stockChange;

		if (newStock < 0) {
			throw new RuntimeException("Insufficient stock for product: " + product.getProductName());
		}

		product.setStockQuantity(newStock);
		Product updated = repo.save(product);

		return mapper.map(updated, ProductResponseDto.class);
	}

}
