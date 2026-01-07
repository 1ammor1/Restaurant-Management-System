package com.example.restaurant.mapper;

import com.example.restaurant.dto.ProductDto;
import com.example.restaurant.model.Product;
import com.example.restaurant.model.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(source = "categoryId", target = "category.id")
    Product toEntity(ProductDto dto);

    @Mapping(source = "category.id", target = "categoryId")
    ProductDto toDto(Product entity);

    List<ProductDto> toDtoList(List<Product> entities);
    List<Product> toEntityList(List<ProductDto> dtos);
}
