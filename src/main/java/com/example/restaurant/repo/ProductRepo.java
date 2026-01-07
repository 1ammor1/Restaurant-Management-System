package com.example.restaurant.repo;

import com.example.restaurant.model.Product;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {
    List<Product> findByCategoryId(Long categoryId);

    List<Product> findProductsByCategoryId(Long categoryId, Sort sort);

    List<Product> findByNameStartingWith(String name);
}
