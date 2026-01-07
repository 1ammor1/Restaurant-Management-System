package com.example.restaurant.service.impl;

import com.example.restaurant.dto.CategoryDto;
import com.example.restaurant.exception.BusinessException;
import com.example.restaurant.mapper.CategoryMapper;
import com.example.restaurant.model.Category;
import com.example.restaurant.repo.CategoryRepo;
import com.example.restaurant.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepo categoryRepo;
    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public List<CategoryDto> findAll() {
        List<Category>  categories = categoryRepo.findAll();
        return categoryMapper.toDtoList(categories);
    }

    @Override
    public CategoryDto findById(Long id) {
        Category category = categoryRepo.findById(id).orElse(null);
        if (category == null) { throw new BusinessException("category.not.found"); }
        return categoryMapper.toDto(category);
    }

    @Override
    public CategoryDto save(CategoryDto categoryDto) {
        Category category = categoryMapper.toEntity(categoryDto);
        category = categoryRepo.save(category);
        return categoryMapper.toDto(category);
    }

    @Override
    public CategoryDto update(CategoryDto categoryDto) {
        Category isExist = categoryRepo.findById(categoryDto.getId()).orElse(null);
        if (isExist == null) { throw new BusinessException("category.not.found"); }
        categoryDto.setId(categoryDto.getId());
        Category category = categoryMapper.toEntity(categoryDto);
        category = categoryRepo.save(category);
        return categoryMapper.toDto(category);
    }

    @Override
    public void delete(Long id) {
        Category category = categoryRepo.findById(id).orElse(null);
        if (category == null) { throw new BusinessException("category.not.found"); }
        categoryRepo.deleteById(id);
    }

    @Override
    public List<CategoryDto> bulkSave(List<CategoryDto> categoryDtos) {
        List<Category> categories = categoryMapper.toEntityList(categoryDtos);
        categoryRepo.saveAll(categories);
        return categoryMapper.toDtoList(categories);
    }

    @Override
    public void bulkDelete(List<CategoryDto> categoryDtos) {
        List<Category> categories = categoryMapper.toEntityList(categoryDtos);
        categoryRepo.deleteAll(categories);
    }
}
