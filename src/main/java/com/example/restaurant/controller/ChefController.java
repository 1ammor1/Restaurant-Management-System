package com.example.restaurant.controller;

import com.example.restaurant.dto.ChefDto;
import com.example.restaurant.service.ChefService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chefs")
public class ChefController {

    @Autowired
    private ChefService chefService;

    @PostMapping
    public ResponseEntity<ChefDto> createChef(@Valid @RequestBody ChefDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(chefService.save(dto));
    }

    @GetMapping("/all")
    public ResponseEntity<List<ChefDto>> getAllChefs() {
        return ResponseEntity.ok(chefService.findAll());
    }
}
