package com.service;

import java.util.List;

import com.dto.CategoryRequestDto;
import com.dto.CategoryResponseDto;

public interface CategoryService {
	CategoryResponseDto addCategory(CategoryRequestDto requestDto);

	List<CategoryResponseDto> allCategory();

	CategoryResponseDto getCategoryById(Integer id);

	Boolean deletecategoryBYId(Integer id);

	CategoryResponseDto updateCatergory(CategoryRequestDto requestDto, Integer id);

}
