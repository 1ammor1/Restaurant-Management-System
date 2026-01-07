package com.example.restaurant.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductDto implements Serializable {

    private Long id;

    @NotBlank(message="Name is required")
    private String name;

    @NotBlank(message="Description is required")
    private String description;

    private String imagePath;

    @NotNull(message="Price is required")
    private Float price;

    @NotNull(message="Category ID is required")
    private Long categoryId;
}
