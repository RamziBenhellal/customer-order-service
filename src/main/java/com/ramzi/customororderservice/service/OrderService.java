package com.ramzi.customororderservice.service;

import com.ramzi.customororderservice.dto.CustomerDto;
import com.ramzi.customororderservice.dto.ItemDto;
import com.ramzi.customororderservice.dto.OrderRequest;
import com.ramzi.customororderservice.dto.OrderResponse;
import com.ramzi.customororderservice.entity.Customer;
import com.ramzi.customororderservice.entity.Item;
import com.ramzi.customororderservice.entity.Order;
import com.ramzi.customororderservice.entity.OrderStatus;
import com.ramzi.customororderservice.exception.ResourceNotFoundException;
import com.ramzi.customororderservice.repository.CustomerRepository;
import com.ramzi.customororderservice.repository.OrderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final CustomerService customerService;

    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    public OrderResponse createOrder(OrderRequest request) {
        Customer customer = customerService.getById(request.getCustomerId());
        Order order = new Order();

        order.setCustomer(customer);
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus(OrderStatus.CREATED);

        List<Item> items = new ArrayList<>();
        request.getItems().forEach(orderItem -> {
            Item item = new Item();
            item.setOrder(order);
            item.setProductId(orderItem.getProductId());
            item.setProductName(orderItem.getProductName());
            item.setQuantity(orderItem.getQuantity());
            item.setUnitPrice(orderItem.getUnitPrice());
            items.add(item);
        });
        order.setItems(items);

        Order saved = orderRepository.save(order);
        return mapToResponse(saved);
    }

    public OrderResponse getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: "+id));
        return mapToResponse(order);
    }

    public List<OrderResponse> getOrdersByCustomerId(Long customerId) {
        return orderRepository.findByCustomerId(customerId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public OrderResponse updateOrderStatus(Long id, OrderStatus status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: "+id));
        order.setStatus(status);
        return mapToResponse(order);
    }

    private OrderResponse mapToResponse(Order order) {
        OrderResponse response = new OrderResponse();
        response.setId(order.getId());
        response.setCreatedAt(order.getCreatedAt());
        response.setStatus(order.getStatus());

        CustomerDto customerDto = new CustomerDto();
        customerDto.setId(order.getCustomer().getId());
        customerDto.setFirstname(order.getCustomer().getFirstname());
        customerDto.setLastname(order.getCustomer().getLastname());
        customerDto.setEmail(order.getCustomer().getEmail());

        response.setCustomer(customerDto);

        List<ItemDto> itemDtos = order.getItems().stream().map(
                item -> {
                    ItemDto itemDto = new ItemDto();
                    itemDto.setProductId(item.getProductId());
                    itemDto.setProductName(item.getProductName());
                    itemDto.setQuantity(item.getQuantity());
                    itemDto.setUnitPrice(item.getUnitPrice());
                    return itemDto;
                }
        ).toList();
        response.setItems(itemDtos);
        return response;
    }
}
