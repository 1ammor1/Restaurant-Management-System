package com.example.restaurant.service;

import com.example.restaurant.dto.ChefDto;
import java.util.List;

public interface ChefService {

    ChefDto save(ChefDto dto);

    List<ChefDto> findAll();

}
