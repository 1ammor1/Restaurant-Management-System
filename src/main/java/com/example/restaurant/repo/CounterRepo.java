package com.example.restaurant.repo;

import com.example.restaurant.model.Counter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.persistence.LockModeType;
import java.util.Optional;

@Repository
public interface CounterRepo extends JpaRepository<Counter, Long> {
    
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT c FROM Counter c WHERE c.counterType = :type")
    Optional<Counter> findByCounterTypeWithLock(@Param("type") String counterType);
    
    Optional<Counter> findByCounterType(String counterType);
    
    @Modifying
    @Query("UPDATE Counter c SET c.currentValue = 0 WHERE c.counterType = :type")
    void resetCounter(@Param("type") String counterType);
}

