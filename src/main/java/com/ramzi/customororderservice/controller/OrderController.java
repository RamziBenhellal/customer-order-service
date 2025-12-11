package com.ramzi.customororderservice.controller;

import com.ramzi.customororderservice.dto.OrderRequest;
import com.ramzi.customororderservice.dto.OrderResponse;
import com.ramzi.customororderservice.entity.OrderStatus;
import com.ramzi.customororderservice.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public List<OrderResponse> getOrders() {
        return orderService.getAllOrders();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse create(@Valid @RequestBody OrderRequest orderRequest) {
        return orderService.createOrder(orderRequest);
    }

    @GetMapping("/{id}")
    public OrderResponse getById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @GetMapping("/customer/{customerId}")
    public List<OrderResponse> getByCustomerId(@PathVariable Long customerId) {
        return orderService.getOrdersByCustomerId(customerId);
    }

    @PatchMapping("/{id}/status/{status}")
    public OrderResponse updateStatus(@PathVariable Long id, @PathVariable OrderStatus status) {
        return orderService.updateOrderStatus(id,status);
    }

}
