package com.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.dto.CategoryRequestDto;
import com.dto.CategoryResponseDto;
import com.service.CategoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    //  Create Category
    @PostMapping
    public ResponseEntity<CategoryResponseDto> addCategory(@RequestBody CategoryRequestDto requestDto) {
        CategoryResponseDto savedCategory = categoryService.addCategory(requestDto);
        return ResponseEntity.ok(savedCategory);
    }

    //  Get All Categories
    @GetMapping
    public ResponseEntity<List<CategoryResponseDto>> getAllCategories() {
        return ResponseEntity.ok(categoryService.allCategory());
    }

    //  Get Category by ID
    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponseDto> getCategoryById(@PathVariable Integer id) {
        return ResponseEntity.ok(categoryService.getCategoryById(id));
    }

    //  Delete Category by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteCategory(@PathVariable Integer id) {
        return ResponseEntity.ok(categoryService.deletecategoryBYId(id));
    }

    //  Update Category by ID
    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponseDto> updateCategory(
            @RequestBody CategoryRequestDto requestDto,
            @PathVariable Integer id) {
        return ResponseEntity.ok(categoryService.updateCatergory(requestDto, id));
    }
}

