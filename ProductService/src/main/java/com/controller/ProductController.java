package com.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.dto.ProductRequestDto;
import com.dto.ProductResponseDto;
import com.service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // Create Product
    @PostMapping
    public ResponseEntity<ProductResponseDto> createProduct(@RequestBody ProductRequestDto dto) {
        return ResponseEntity.ok(productService.createProduct(dto));
    }

    // Get All Products
    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> getAllProducts() {
        return ResponseEntity.ok(productService.allProduct());
    }

    // Get Product by ID
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDto> getProductById(@PathVariable Integer id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    // Delete Product by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteProductById(@PathVariable Integer id) {
        return ResponseEntity.ok(productService.deleteProductById(id));
    }

    // Update Product Stock
    @PatchMapping("/{id}/stock/{change}")
    public ResponseEntity<ProductResponseDto> updateStock(
            @PathVariable("id") Integer productId,
            @PathVariable("change") Integer change) {
        return ResponseEntity.ok(productService.updateStock(productId, change));
    }
}

