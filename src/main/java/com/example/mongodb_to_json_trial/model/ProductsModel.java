package com.example.mongodb_to_json_trial.model;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "products")
public class ProductsModel {
    @Id
    private String id;

    @Field("name")
    @NotNull
    private String name;

    @Field("price")
    @NotNull
    @DecimalMin("0.00")
    private BigDecimal price;

    @Field("categoryId")
    private String categoryId;

    private CategoryModel category;


}
