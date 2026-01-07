package com.example.restaurant.mapper;

import com.example.restaurant.dto.ChefDto;
import com.example.restaurant.model.Chef;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ChefMapper {

    Chef toEntity(ChefDto dto);

    ChefDto toDto(Chef entity);

    List<ChefDto> toDtoList(List<Chef> entities);
    List<Chef> toEntityList(List<ChefDto> dtos);
}
