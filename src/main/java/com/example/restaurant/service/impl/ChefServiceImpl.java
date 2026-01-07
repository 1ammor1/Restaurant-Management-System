package com.example.restaurant.service.impl;

import com.example.restaurant.dto.ChefDto;
import com.example.restaurant.mapper.ChefMapper;
import com.example.restaurant.model.Chef;
import com.example.restaurant.repo.ChefRepo;
import com.example.restaurant.service.ChefService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChefServiceImpl implements ChefService {

    @Autowired
    private ChefRepo chefRepo;

    @Autowired
    private ChefMapper chefMapper;

    @Override
    public ChefDto save(ChefDto dto) {
        Chef chef = chefMapper.toEntity(dto);
        chef = chefRepo.save(chef);
        return chefMapper.toDto(chef);
    }

    @Override
    public List<ChefDto> findAll() {
        return chefMapper.toDtoList(chefRepo.findAll());
    }
}
