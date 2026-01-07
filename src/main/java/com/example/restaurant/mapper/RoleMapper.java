package com.example.restaurant.mapper;

import com.example.restaurant.dto.RoleDto;
import com.example.restaurant.model.Role;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    Role toEntity(RoleDto dto);
    RoleDto toDto(Role entity);
    List<RoleDto> toDtoList(List<Role> entities);
}
