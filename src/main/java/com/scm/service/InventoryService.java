package com.scm.service;

import com.scm.dto.InventoryAdjustmentRequest;
import com.scm.entity.Inventory;
import com.scm.entity.InventoryMovement;
import com.scm.exception.ResourceNotFoundException;
import com.scm.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {
    private final InventoryRepository inventoryRepository;
    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;
    private final InventoryMovementRepository movementRepository;

    public InventoryService(InventoryRepository inventoryRepository, ProductRepository productRepository, WarehouseRepository warehouseRepository, InventoryMovementRepository movementRepository) {
        this.inventoryRepository = inventoryRepository;
        this.productRepository = productRepository;
        this.warehouseRepository = warehouseRepository;
        this.movementRepository = movementRepository;
    }

    public List<Inventory> all() { return inventoryRepository.findAll(); }

    @Transactional
    public Inventory adjust(InventoryAdjustmentRequest request) {
        var product = productRepository.findById(request.getProductId()).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        var warehouse = warehouseRepository.findById(request.getWarehouseId()).orElseThrow(() -> new ResourceNotFoundException("Warehouse not found"));

        Inventory inventory = inventoryRepository.findByProductIdAndWarehouseId(product.getId(), warehouse.getId())
                .orElse(Inventory.builder().product(product).warehouse(warehouse).quantity(0).build());

        inventory.setQuantity(Math.max(0, inventory.getQuantity() + request.getDelta()));
        Inventory saved = inventoryRepository.save(inventory);

        movementRepository.save(InventoryMovement.builder()
                .inventory(saved)
                .delta(request.getDelta())
                .reason(request.getReason())
                .build());

        return saved;
    }
}
