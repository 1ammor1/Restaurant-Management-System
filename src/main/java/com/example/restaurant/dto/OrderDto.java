package com.example.restaurant.dto;

import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
public class OrderDto {

    private Long id;

    private String code;

    private Double totalPrice;

    private Integer totalNumber;

    private List<Long> productIds;

    private Long userId;
}
