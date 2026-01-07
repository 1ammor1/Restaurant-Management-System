package com.example.restaurant.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.restaurant.model.Category;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepo extends JpaRepository<Category, Long> {
}
