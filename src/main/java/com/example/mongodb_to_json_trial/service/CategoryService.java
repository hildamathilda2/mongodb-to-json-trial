package com.example.mongodb_to_json_trial.service;

import com.example.mongodb_to_json_trial.dto.CategoryRequestDTO;
import com.example.mongodb_to_json_trial.dto.CategoryResponseDTO;
import com.example.mongodb_to_json_trial.exception.ResourceNotFoundException;
import com.example.mongodb_to_json_trial.mapper.CategoryRequestMapper;
import com.example.mongodb_to_json_trial.mapper.CategoryResponseMapper;
import com.example.mongodb_to_json_trial.model.CategoryModel;
import com.example.mongodb_to_json_trial.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    public CategoryResponseDTO createCategory(CategoryRequestDTO categoryDto) {
        CategoryModel category = CategoryRequestMapper.INSTANCE.toEntity(categoryDto);
        CategoryModel savedCategory = categoryRepository.save(category);
        return CategoryResponseMapper.INSTANCE.toDto(savedCategory);
    }

    public CategoryResponseDTO getCategoryById(String id) {
        CategoryModel category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Category not found with id: %s", id)));
        return CategoryResponseMapper.INSTANCE.toDto(category);
    }

    public List<CategoryResponseDTO> getAllCategory() {
        List<CategoryModel> categories = categoryRepository.findAll();
        return categories.stream()
                .map(CategoryResponseMapper.INSTANCE::toDto)
                .collect(Collectors.toList());
    }
}
