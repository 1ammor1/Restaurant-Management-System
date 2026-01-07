package com.example.restaurant.repo;

import com.example.restaurant.model.Role;
import com.example.restaurant.model.RoleCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepo extends JpaRepository<Role, Long> {
    Optional<Role> findByCode(RoleCode code);
}
