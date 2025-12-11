package com.ramzi.customororderservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {

    @NotNull
    private Long customerId;

    @NotNull
    private List<ItemDto> items;
}
