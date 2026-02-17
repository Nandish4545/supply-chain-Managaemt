package com.scm.controller;

import com.scm.entity.Shipment;
import com.scm.entity.ShipmentStatus;
import com.scm.service.ShipmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/shipments")
public class ShipmentController {
    private final ShipmentService shipmentService;

    public ShipmentController(ShipmentService shipmentService) {
        this.shipmentService = shipmentService;
    }

    @GetMapping
    public List<Shipment> list() { return shipmentService.list(); }

    @PostMapping
    public Shipment create(@RequestBody Map<String, String> body) {
        return shipmentService.create(Long.valueOf(body.get("orderId")), body.get("carrier"));
    }

    @PatchMapping("/{id}/status")
    public Shipment updateStatus(@PathVariable Long id, @RequestParam ShipmentStatus status) { return shipmentService.updateStatus(id, status); }
}
