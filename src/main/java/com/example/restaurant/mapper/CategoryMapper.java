package com.example.restaurant.mapper;

import com.example.restaurant.dto.CategoryDto;
import com.example.restaurant.model.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    Category toEntity (CategoryDto categoryDto);
    CategoryDto toDto(Category category);

    List<CategoryDto> toDtoList(List<Category> categories);
    List<Category> toEntityList(List<CategoryDto> categories);

}
