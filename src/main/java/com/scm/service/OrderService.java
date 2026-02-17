package com.scm.service;

import com.scm.entity.CustomerOrder;
import com.scm.entity.OrderStatus;
import com.scm.exception.ResourceNotFoundException;
import com.scm.repository.CustomerOrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final CustomerOrderRepository orderRepository;

    public OrderService(CustomerOrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<CustomerOrder> list() { return orderRepository.findAll(); }

    public CustomerOrder create(CustomerOrder order) {
        order.setStatus(OrderStatus.CREATED);
        return orderRepository.save(order);
    }

    public CustomerOrder updateStatus(Long id, OrderStatus status) {
        var order = orderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        order.setStatus(status);
        return orderRepository.save(order);
    }
}
