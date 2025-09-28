package com.service;

import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.dto.ProductResponseDto;

@Component
public class ProductClient {

	private final RestTemplate template;

	/*
	 * public ProductClient(RestTemplateBuilder templateBuilder) { this.template =
	 * templateBuilder.build(); }
	 */

	public ProductClient(RestTemplate template) {
		this.template = template;
	}

	public ProductResponseDto getProductName(Integer productId) {
		System.out.println(productId + "->This is The productClient id");
		String url = "http://ProductServices/products/" + productId;
		return template.getForObject(url, ProductResponseDto.class);

	}

	public void updateStock(Integer productId, Integer quantity) {
		String url = "http://ProductServices/products/" + productId + "/stock/" + quantity;
		template.patchForObject(url, null, Void.class);
	}

}
