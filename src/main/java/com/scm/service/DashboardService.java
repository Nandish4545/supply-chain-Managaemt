package com.scm.service;

import com.scm.repository.*;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {
    private final InventoryRepository inventoryRepository;
    private final CustomerOrderRepository customerOrderRepository;
    private final SupplierRepository supplierRepository;

    public DashboardService(InventoryRepository inventoryRepository, CustomerOrderRepository customerOrderRepository, SupplierRepository supplierRepository) {
        this.inventoryRepository = inventoryRepository;
        this.customerOrderRepository = customerOrderRepository;
        this.supplierRepository = supplierRepository;
    }

    public Map<String, Object> kpis() {
        Map<String, Object> map = new HashMap<>();
        map.put("totalInventoryRecords", inventoryRepository.count());
        map.put("totalOrders", customerOrderRepository.count());
        map.put("totalSuppliers", supplierRepository.count());
        map.put("lowStockItems", inventoryRepository.findAll().stream().filter(i -> i.getQuantity() <= i.getProduct().getReorderThreshold()).count());
        map.put("supplierScores", supplierRepository.findAll().stream().map(s -> Map.of("name", s.getName(), "score", s.getReliabilityScore() == null ? 0 : s.getReliabilityScore())).toList());
        return map;
    }
}
