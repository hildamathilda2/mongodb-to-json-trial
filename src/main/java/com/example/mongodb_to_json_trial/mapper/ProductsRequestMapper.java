package com.example.mongodb_to_json_trial.mapper;

import com.example.mongodb_to_json_trial.dto.ProductsRequestDTO;
import com.example.mongodb_to_json_trial.exception.ResourceNotFoundException;
import com.example.mongodb_to_json_trial.model.CategoryModel;
import com.example.mongodb_to_json_trial.model.ProductsModel;
import com.example.mongodb_to_json_trial.repository.CategoryRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class ProductsRequestMapper {

    @Autowired
    private CategoryRepository categoryRepository;

    public ProductsModel toEntity(ProductsRequestDTO dto) {
        ProductsModel product = new ProductsModel();
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());

        CategoryModel category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        product.setCategory(category);

        return product;
    }
}

