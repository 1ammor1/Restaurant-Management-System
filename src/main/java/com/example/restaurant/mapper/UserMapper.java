package com.example.restaurant.mapper;

import com.example.restaurant.dto.UserDto;
import com.example.restaurant.model.Role;
import com.example.restaurant.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserDto toDto(User entity);
    User toEntity(UserDto dto);

    // لازم تضيف method لتحويل قائمة
    default List<UserDto> toDtoList(List<User> entities) {
        if (entities == null) return null;
        return entities.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    default List<User> toEntityList(List<UserDto> dtos) {
        if (dtos == null) return null;
        return dtos.stream()
                .map(this::toEntity)
                .collect(Collectors.toList());
    }
}


