package com.ramzi.customororderservice.repository;

import com.ramzi.customororderservice.entity.Order;
import com.ramzi.customororderservice.entity.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByCustomerId(Long customerId);
    List<Order> findByStatus(OrderStatus orderStatus);
}
