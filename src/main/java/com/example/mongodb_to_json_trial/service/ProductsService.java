package com.example.mongodb_to_json_trial.service;

import com.example.mongodb_to_json_trial.dto.ProductsRequestDTO;
import com.example.mongodb_to_json_trial.dto.ProductsResponseDTO;
import com.example.mongodb_to_json_trial.exception.ResourceNotFoundException;
import com.example.mongodb_to_json_trial.mapper.ProductsRequestMapper;
import com.example.mongodb_to_json_trial.mapper.ProductsResponseMapper;
import com.example.mongodb_to_json_trial.model.ProductsModel;
import com.example.mongodb_to_json_trial.repository.ProductsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductsService {
    @Autowired
    private ProductsRepository productsRepository;

    @Autowired
    private ProductsRequestMapper productsRequestMapper;

    @Autowired
    private ProductsResponseMapper productsResponseMapper;

    public ProductsResponseDTO createProduct(ProductsRequestDTO dto) {
        ProductsModel product = productsRequestMapper.toEntity(dto);
        ProductsModel saved = productsRepository.save(product);
        return productsResponseMapper.toDto(saved);
    }

    public ProductsResponseDTO getProductById(String id) {
        ProductsModel product = productsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        return productsResponseMapper.toDto(product);
    }

    public List<ProductsResponseDTO> getAllProducts() {
        return productsRepository.findAll().stream()
                .map(productsResponseMapper::toDto)
                .collect(Collectors.toList());
    }



}
