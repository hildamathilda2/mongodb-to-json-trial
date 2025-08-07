package com.example.mongodb_to_json_trial.repository;

import com.example.mongodb_to_json_trial.model.ProductsModel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductsRepository extends MongoRepository<ProductsModel, String> {
    List<ProductsModel> findByCategoryId(String categoryId);
    Optional<ProductsModel> findByName(String name);
    @Query(value = "{ 'name': ?0 }", fields = "{ 'categoryId' : 1 }")
    Optional<ProductsModel> findCategoryIdByName(String name);

}

