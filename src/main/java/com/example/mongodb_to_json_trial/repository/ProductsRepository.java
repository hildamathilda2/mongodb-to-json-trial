package com.example.mongodb_to_json_trial.repository;

import com.example.mongodb_to_json_trial.model.ProductsModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductsRepository extends MongoRepository<ProductsModel, String> {

}
