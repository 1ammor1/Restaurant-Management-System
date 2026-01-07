package com.example.restaurant.service;

import com.example.restaurant.dto.CategoryDto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface CategoryService {

    List<CategoryDto> findAll();
    CategoryDto findById(Long id);
    CategoryDto save(CategoryDto categoryDto);
    CategoryDto update(CategoryDto categoryDto);
    void delete(Long id);
    List<CategoryDto> bulkSave(List<CategoryDto> categoryDtos);
    void bulkDelete(List<CategoryDto> categoryDtos);
}
