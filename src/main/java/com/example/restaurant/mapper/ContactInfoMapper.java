package com.example.restaurant.mapper;

import com.example.restaurant.dto.ContactInfoDto;
import com.example.restaurant.model.ContactInfo;
import com.example.restaurant.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ContactInfoMapper {

    @Mapping(source = "userId", target = "user.id")
    ContactInfo toEntity(ContactInfoDto dto);

    @Mapping(source = "user.id", target = "userId")
    ContactInfoDto toDto(ContactInfo entity);

    List<ContactInfoDto> toDtoList(List<ContactInfo> entities);
    List<ContactInfo> toEntityList(List<ContactInfoDto> dtos);
}
