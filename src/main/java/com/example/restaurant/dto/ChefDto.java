package com.example.restaurant.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChefDto {

    private Long id;

    @NotBlank(message = "chef.name.required")
    private String name;

    @NotBlank(message = "chef.spec.required")
    private String spec;

    private String logoPath;
    private String faceLink;
    private String tweLink;
    private String instaLink;
}
