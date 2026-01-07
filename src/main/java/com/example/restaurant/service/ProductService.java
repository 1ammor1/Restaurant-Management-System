package com.example.restaurant.service;

import com.example.restaurant.dto.ProductDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {

    Page<ProductDto> findAll(int page, int size);
    ProductDto findById(Long id);
    List<ProductDto> findByCategoryId(Long categoryId);

    ProductDto save(ProductDto dto);
    ProductDto update(ProductDto dto);

    void delete(Long id);

    List<ProductDto> bulkSave(List<ProductDto> dtos);
    void bulkDelete(List<Long> ids);

    List<ProductDto> searchByNameOrDesc(String keyword);
}
