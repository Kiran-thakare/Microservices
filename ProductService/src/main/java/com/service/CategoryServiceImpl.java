package com.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dto.CategoryRequestDto;
import com.dto.CategoryResponseDto;
import com.dto.ResourceNotFoundException;
import com.model.Category;
import com.repo.CategoryRepo;

@Service
public class CategoryServiceImpl implements CategoryService {

	@Autowired
	CategoryRepo categoryRepo;

	@Autowired
	ModelMapper mapper;

	@Override
	public CategoryResponseDto addCategory(CategoryRequestDto requestDto) {

		Category category = mapper.map(requestDto, Category.class);
		Category save = categoryRepo.save(category);

		return mapper.map(save, CategoryResponseDto.class);
	}

	@Override
	public List<CategoryResponseDto> allCategory() {
		List<Category> all = categoryRepo.findAll();
		List<CategoryResponseDto> collect = all.stream().map(e -> mapper.map(e, CategoryResponseDto.class))
				.collect(Collectors.toList());
		return collect;
	}

	@Override
	public CategoryResponseDto getCategoryById(Integer id) {

		Category category = categoryRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Not Found data this Id:-" + id));
		return mapper.map(category, CategoryResponseDto.class);
	}

	@Override
	public Boolean deletecategoryBYId(Integer id) {
		if (!categoryRepo.existsById(id)) {
			return false;
		}

		categoryRepo.deleteById(id);
		return true;
	}

	@Override
	public CategoryResponseDto updateCatergory(CategoryRequestDto requestDto, Integer id) {
		Category category = categoryRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Not Found data this Id:-" + id));
		category.setCategoryName(requestDto.getCategoryName());
		category.setDescription(requestDto.getDescription());
		Category save = categoryRepo.save(category);
		return mapper.map(save, CategoryResponseDto.class);
	}

}
