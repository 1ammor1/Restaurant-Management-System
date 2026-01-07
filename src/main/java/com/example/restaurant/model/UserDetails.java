package com.example.restaurant.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class UserDetails extends BaseEntity {

    private Integer age;

    private String phoneNumber;

    private String address;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}
