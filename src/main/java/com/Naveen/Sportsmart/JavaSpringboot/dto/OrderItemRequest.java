package com.Naveen.Sportsmart.JavaSpringboot.dto;

import lombok.Data;

@Data
public class OrderItemRequest {

    private Long productId;
    private int quantity;
}
