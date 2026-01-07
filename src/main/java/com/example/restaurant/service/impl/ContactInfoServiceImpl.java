package com.example.restaurant.service.impl;

import com.example.restaurant.dto.ContactInfoDto;
import com.example.restaurant.mapper.ContactInfoMapper;
import com.example.restaurant.model.ContactInfo;
import com.example.restaurant.model.User;
import com.example.restaurant.repo.ContactInfoRepo;
import com.example.restaurant.repo.UserRepo;
import com.example.restaurant.service.ContactInfoService;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Service
public class ContactInfoServiceImpl implements ContactInfoService {

    @Autowired
    private ContactInfoRepo contactInfoRepo;

    @Autowired
    private ContactInfoMapper contactInfoMapper;

    @Autowired
    private UserRepo userRepo;

    @Override
    public ContactInfoDto save(ContactInfoDto dto) {
        ContactInfo contact = contactInfoMapper.toEntity(dto);

        if (dto.getUserId() != null) {
            User user = userRepo.findById(dto.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            contact.setUser(user);
        }

        contact = contactInfoRepo.save(contact);
        return contactInfoMapper.toDto(contact);
    }

    @Override
    public List<ContactInfoDto> findAll() {
        List<ContactInfo> contacts = contactInfoRepo.findAll();
        return contactInfoMapper.toDtoList(contacts);
    }
}
