package com.scm.controller;

import com.scm.dto.InventoryAdjustmentRequest;
import com.scm.entity.Inventory;
import com.scm.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {
    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping
    public List<Inventory> all() { return inventoryService.all(); }

    @PostMapping("/adjust")
    public Inventory adjust(@RequestBody @Valid InventoryAdjustmentRequest request) { return inventoryService.adjust(request); }
}
