package com.example.mongodb_to_json_trial.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryRequestDTO {

    private String id;

    @NotBlank(message = "Category name is required")
    private String name;

}
