package com.example.restaurant.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "counters")
@Getter
@Setter
public class Counter extends BaseEntity {

    @Column(name = "counter_type", unique = true, nullable = false)
    private String counterType;

    @Column(name = "current_value", nullable = false)
    private Long currentValue = 0L;
}

