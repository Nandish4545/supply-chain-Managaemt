package com.scm.controller;

import com.scm.dto.PurchaseOrderRequest;
import com.scm.entity.PurchaseOrder;
import com.scm.entity.PurchaseOrderStatus;
import com.scm.service.ProcurementService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/procurement")
public class ProcurementController {
    private final ProcurementService procurementService;

    public ProcurementController(ProcurementService procurementService) {
        this.procurementService = procurementService;
    }

    @GetMapping("/purchase-orders")
    public List<PurchaseOrder> list() { return procurementService.list(); }

    @PostMapping("/purchase-orders")
    public PurchaseOrder create(@RequestBody @Valid PurchaseOrderRequest request) { return procurementService.create(request); }

    @PatchMapping("/purchase-orders/{id}/status")
    public PurchaseOrder updateStatus(@PathVariable Long id, @RequestParam PurchaseOrderStatus status) {
        return procurementService.updateStatus(id, status);
    }
}
