package com.scm.controller;

import com.scm.entity.CustomerOrder;
import com.scm.entity.OrderStatus;
import com.scm.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<CustomerOrder> list() { return orderService.list(); }

    @PostMapping
    public CustomerOrder create(@RequestBody CustomerOrder order) { return orderService.create(order); }

    @PatchMapping("/{id}/status")
    public CustomerOrder updateStatus(@PathVariable Long id, @RequestParam OrderStatus status) { return orderService.updateStatus(id, status); }
}
