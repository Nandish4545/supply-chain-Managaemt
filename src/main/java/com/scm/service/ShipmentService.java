package com.scm.service;

import com.scm.entity.Shipment;
import com.scm.entity.ShipmentStatus;
import com.scm.exception.ResourceNotFoundException;
import com.scm.repository.CustomerOrderRepository;
import com.scm.repository.ShipmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShipmentService {
    private final ShipmentRepository shipmentRepository;
    private final CustomerOrderRepository orderRepository;

    public ShipmentService(ShipmentRepository shipmentRepository, CustomerOrderRepository orderRepository) {
        this.shipmentRepository = shipmentRepository;
        this.orderRepository = orderRepository;
    }

    public List<Shipment> list() { return shipmentRepository.findAll(); }

    public Shipment create(Long orderId, String carrier) {
        var order = orderRepository.findById(orderId).orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        Shipment shipment = Shipment.builder().orderRef(order).carrier(carrier).status(ShipmentStatus.CREATED).build();
        return shipmentRepository.save(shipment);
    }

    public Shipment updateStatus(Long id, ShipmentStatus status) {
        var shipment = shipmentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Shipment not found"));
        shipment.setStatus(status);
        return shipmentRepository.save(shipment);
    }
}
