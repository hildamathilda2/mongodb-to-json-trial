package com.example.mongodb_to_json_trial.mapper;

import com.example.mongodb_to_json_trial.dto.ProductsResponseDTO;
import com.example.mongodb_to_json_trial.model.CategoryModel;
import com.example.mongodb_to_json_trial.model.ProductsModel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", uses = { CategoryResponseMapper.class })
public interface ProductsResponseMapper {
    ProductsResponseMapper INSTANCE = Mappers.getMapper(ProductsResponseMapper.class);

    ProductsResponseDTO toDto(ProductsModel product);
}
