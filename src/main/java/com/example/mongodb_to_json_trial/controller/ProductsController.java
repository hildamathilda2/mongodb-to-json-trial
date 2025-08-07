package com.example.mongodb_to_json_trial.controller;

import com.example.mongodb_to_json_trial.dto.ProductsRequestDTO;
import com.example.mongodb_to_json_trial.dto.ProductsResponseDTO;
import com.example.mongodb_to_json_trial.service.ProductsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductsController {
    private final ProductsService productsService;

    public ProductsController(ProductsService productsService) {
        this.productsService = productsService;
    }

    @PostMapping
    public ResponseEntity<ProductsResponseDTO> createProduct(@RequestBody ProductsRequestDTO dto) {
        ProductsResponseDTO response = productsService.createProduct(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductsResponseDTO> getProductById(@PathVariable String id) {
        ProductsResponseDTO response = productsService.getProductById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("")
    public ResponseEntity<List<ProductsResponseDTO>> getAllProducts() {
        List<ProductsResponseDTO> products = productsService.getAllProducts();
        return ResponseEntity.ok(products);
    }

}
