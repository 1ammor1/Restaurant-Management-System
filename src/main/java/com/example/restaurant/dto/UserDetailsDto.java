package com.example.restaurant.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDetailsDto {
    private Long id;
    private Integer age;
    private String phoneNumber;
    private String address;
    private Long userId;
}
