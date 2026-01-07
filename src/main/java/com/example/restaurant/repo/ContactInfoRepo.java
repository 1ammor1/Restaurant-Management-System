package com.example.restaurant.repo;

import com.example.restaurant.model.ContactInfo;
import com.example.restaurant.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContactInfoRepo extends JpaRepository<ContactInfo, Long> {
    /**
     * Find all contact info by user
     */
    List<ContactInfo> findByUser(User user);
}
