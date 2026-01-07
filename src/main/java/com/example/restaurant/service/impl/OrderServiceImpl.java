package com.example.restaurant.service.impl;

import com.example.restaurant.dto.OrderDto;
import com.example.restaurant.exception.BusinessException;
import com.example.restaurant.mapper.OrderMapper;
import com.example.restaurant.model.Counter;
import com.example.restaurant.model.Order;
import com.example.restaurant.model.Product;
import com.example.restaurant.model.User;
import com.example.restaurant.repo.CounterRepo;
import com.example.restaurant.repo.OrderRepo;
import com.example.restaurant.repo.ProductRepo;
import com.example.restaurant.repo.UserRepo;
import com.example.restaurant.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    private static final String ORDER_COUNTER_TYPE = "ORDER";

    @Autowired
    private OrderRepo orderRepo;

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private CounterRepo counterRepo;

    @Override
    public Page<OrderDto> findAll(int page, int size) {
        if(page < 1) throw new BusinessException("invalid.page.number");
        Pageable pageable = PageRequest.of(page - 1, size, Sort.by("id").ascending());
        Page<Order> orders = orderRepo.findAll(pageable);
        if(orders.isEmpty()) throw new BusinessException("no.orders.found");
        return orders.map(orderMapper::toDto);
    }

    @Override
    public OrderDto findById(Long id) {
        Order order = orderRepo.findById(id)
                .orElseThrow(() -> new BusinessException("order.not.found"));
        return orderMapper.toDto(order);
    }

    @Override
    @Transactional
    public OrderDto save(OrderDto dto) {
        List<Product> products = dto.getProductIds().stream()
                .map(id -> productRepo.findById(id)
                        .orElseThrow(() -> new BusinessException("product.not.found.for.order", id.toString())))
                .collect(Collectors.toList());

        User user = userRepo.findById(dto.getUserId())
                .orElseThrow(() -> new BusinessException("user.not.found"));

        String orderCode = generateOrderCode();

        Order order = orderMapper.toEntity(dto, products, user);
        order.setCode(orderCode);
        Order saved = orderRepo.save(order);
        return orderMapper.toDto(saved);
    }


    @Transactional
    private String generateOrderCode() {
        Counter counter = counterRepo.findByCounterTypeWithLock(ORDER_COUNTER_TYPE)
                .orElseThrow(() -> new BusinessException("order.counter.not.found"));

        long currentValue = counter.getCurrentValue();
        counter.setCurrentValue(currentValue + 1);
        counterRepo.save(counter);

        return String.format("#%04d", currentValue);
    }

    @Override
    public OrderDto update(Long id, OrderDto dto) {
        Order existing = orderRepo.findById(id)
                .orElseThrow(() -> new BusinessException("order.not.found"));

        List<Product> products = dto.getProductIds().stream()
                .map(pid -> productRepo.findById(pid)
                        .orElseThrow(() -> new BusinessException("product.not.found.for.order", pid.toString())))
                .collect(Collectors.toList());

        User user = userRepo.findById(dto.getUserId())
                .orElseThrow(() -> new BusinessException("user.not.found"));

        existing.setCode(dto.getCode());
        existing.setTotalPrice(dto.getTotalPrice());
        existing.setTotalNumber(dto.getTotalNumber());
        existing.setProducts(products);
        existing.setUser(user);

        Order saved = orderRepo.save(existing);
        return orderMapper.toDto(saved);
    }

    @Override
    public void delete(Long id) {
        Order order = orderRepo.findById(id)
                .orElseThrow(() -> new BusinessException("order.not.found"));
        orderRepo.delete(order);
    }

    @Override
    @Transactional
    public void resetOrderCounter() {
        Counter counter = counterRepo.findByCounterType(ORDER_COUNTER_TYPE)
                .orElseThrow(() -> new BusinessException("order.counter.not.found"));
        counter.setCurrentValue(0L);
        counterRepo.save(counter);
    }
}
