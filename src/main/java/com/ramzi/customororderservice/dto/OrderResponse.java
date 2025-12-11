package com.ramzi.customororderservice.dto;

import com.ramzi.customororderservice.entity.OrderStatus;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponse {

    private Long id;
    private LocalDateTime createdAt;
    private OrderStatus status;
    private CustomerDto customer;
    private List<ItemDto> items;
}
