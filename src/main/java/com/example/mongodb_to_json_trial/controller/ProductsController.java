package com.example.mongodb_to_json_trial.controller;

import com.example.mongodb_to_json_trial.model.ProductsModel;
import com.example.mongodb_to_json_trial.repository.ProductsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductsController {
    @Autowired
    private ProductsRepository repo;

    @PostMapping()
    public ProductsModel create(@RequestBody ProductsModel p) {
        return repo.save(p);
    }

    @GetMapping("")
    public List<ProductsModel> getAll() {
        return repo.findAll();
    }
}
