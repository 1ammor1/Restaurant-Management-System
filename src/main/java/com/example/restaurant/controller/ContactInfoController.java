package com.example.restaurant.controller;

import com.example.restaurant.dto.ContactInfoDto;
import com.example.restaurant.service.ContactInfoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/contact-info")
public class ContactInfoController {

    @Autowired
    private ContactInfoService contactInfoService;

    @PostMapping
    public ResponseEntity<ContactInfoDto> saveContact(@Valid @RequestBody ContactInfoDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(contactInfoService.save(dto));
    }

    @GetMapping("/all")
    public ResponseEntity<List<ContactInfoDto>> getAllContacts() {
        return ResponseEntity.ok(contactInfoService.findAll());
    }
}
