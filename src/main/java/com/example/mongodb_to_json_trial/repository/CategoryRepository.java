package com.example.mongodb_to_json_trial.repository;

import com.example.mongodb_to_json_trial.model.CategoryModel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends MongoRepository<CategoryModel, String> {
    Optional<CategoryModel> findByName(String name);
}

