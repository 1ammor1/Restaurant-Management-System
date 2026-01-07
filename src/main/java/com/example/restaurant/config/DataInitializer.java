package com.example.restaurant.config;

import com.example.restaurant.model.Counter;
import com.example.restaurant.model.Role;
import com.example.restaurant.model.RoleCode;
import com.example.restaurant.repo.CounterRepo;
import com.example.restaurant.repo.RoleRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RoleRepo roleRepo;

    @Autowired
    private CounterRepo counterRepo;

    private static final String ORDER_COUNTER_TYPE = "ORDER";

    @Override
    public void run(String... args) throws Exception {
        if (roleRepo.findByCode(RoleCode.USER).isEmpty()) {
            Role userRole = new Role();
            userRole.setCode(RoleCode.USER);
            roleRepo.save(userRole);
            System.out.println("Default USER role created");
        }

        if (roleRepo.findByCode(RoleCode.ADMIN).isEmpty()) {
            Role adminRole = new Role();
            adminRole.setCode(RoleCode.ADMIN);
            roleRepo.save(adminRole);
            System.out.println("Default ADMIN role created");
        }

        if (counterRepo.findByCounterType(ORDER_COUNTER_TYPE).isEmpty()) {
            Counter orderCounter = new Counter();
            orderCounter.setCounterType(ORDER_COUNTER_TYPE);
            orderCounter.setCurrentValue(0L);
            counterRepo.save(orderCounter);
            System.out.println("Order counter initialized");
        }
    }
}

