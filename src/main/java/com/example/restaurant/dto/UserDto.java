package com.example.restaurant.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class UserDto {

    private Long id;
    private String username;
    private String password;
    private UserDetailsDto userDetails;
    private Set<Long> roleIds;
}
