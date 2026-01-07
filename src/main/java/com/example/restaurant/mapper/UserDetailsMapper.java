package com.example.restaurant.mapper;

import com.example.restaurant.dto.UserDetailsDto;
import com.example.restaurant.model.UserDetails;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserDetailsMapper {
    UserDetails toEntity(UserDetailsDto dto);
    UserDetailsDto toDto(UserDetails entity);
    List<UserDetailsDto> toDtoList(List<UserDetails> entities);
}
