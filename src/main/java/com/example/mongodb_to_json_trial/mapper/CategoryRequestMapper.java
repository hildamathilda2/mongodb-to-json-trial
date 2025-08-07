package com.example.mongodb_to_json_trial.mapper;

import com.example.mongodb_to_json_trial.dto.CategoryRequestDTO;
import com.example.mongodb_to_json_trial.model.CategoryModel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface CategoryRequestMapper {
    CategoryRequestMapper INSTANCE = Mappers.getMapper(CategoryRequestMapper.class);

    @Mapping(target = "id", ignore = true) // MongoDB will generate the ID
    CategoryModel toEntity(CategoryRequestDTO request);

    CategoryRequestDTO toDto(CategoryModel category);
}
