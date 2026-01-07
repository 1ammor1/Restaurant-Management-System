package com.example.restaurant.service;

import com.example.restaurant.dto.OrderDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface OrderService {

    Page<OrderDto> findAll(int page, int size);

    OrderDto findById(Long id);

    OrderDto save(OrderDto dto);

    OrderDto update(Long id, OrderDto dto);

    void delete(Long id);

    void resetOrderCounter();
}
