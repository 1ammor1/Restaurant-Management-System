package com.example.restaurant.service;

import com.example.restaurant.dto.ContactInfoDto;
import java.util.List;

public interface ContactInfoService {

    ContactInfoDto save(ContactInfoDto dto);

    List<ContactInfoDto> findAll();
}
