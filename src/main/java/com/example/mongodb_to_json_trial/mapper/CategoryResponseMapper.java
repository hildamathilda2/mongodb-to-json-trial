package com.example.mongodb_to_json_trial.mapper;

import com.example.mongodb_to_json_trial.dto.CategoryResponseDTO;
import com.example.mongodb_to_json_trial.model.CategoryModel;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface CategoryResponseMapper {
    CategoryResponseMapper INSTANCE = Mappers.getMapper(CategoryResponseMapper.class);
    CategoryResponseDTO toDto(CategoryModel category);
}
