package com.scm.service;

import com.scm.dto.PurchaseOrderRequest;
import com.scm.entity.PurchaseOrder;
import com.scm.entity.PurchaseOrderItem;
import com.scm.entity.PurchaseOrderStatus;
import com.scm.exception.ResourceNotFoundException;
import com.scm.repository.ProductRepository;
import com.scm.repository.PurchaseOrderRepository;
import com.scm.repository.SupplierRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProcurementService {
    private final PurchaseOrderRepository purchaseOrderRepository;
    private final SupplierRepository supplierRepository;
    private final ProductRepository productRepository;

    public ProcurementService(PurchaseOrderRepository purchaseOrderRepository, SupplierRepository supplierRepository, ProductRepository productRepository) {
        this.purchaseOrderRepository = purchaseOrderRepository;
        this.supplierRepository = supplierRepository;
        this.productRepository = productRepository;
    }

    public List<PurchaseOrder> list() { return purchaseOrderRepository.findAll(); }

    @Transactional
    public PurchaseOrder create(PurchaseOrderRequest request) {
        var supplier = supplierRepository.findById(request.getSupplierId()).orElseThrow(() -> new ResourceNotFoundException("Supplier not found"));
        PurchaseOrder po = PurchaseOrder.builder().supplier(supplier).status(PurchaseOrderStatus.PENDING_APPROVAL).build();
        double total = 0;
        for (var item : request.getItems()) {
            var product = productRepository.findById(item.getProductId()).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
            var line = PurchaseOrderItem.builder()
                    .purchaseOrder(po)
                    .product(product)
                    .quantity(item.getQuantity())
                    .unitPrice(item.getUnitPrice())
                    .build();
            po.getItems().add(line);
            total += item.getQuantity() * item.getUnitPrice();
        }
        po.setTotalAmount(total);
        return purchaseOrderRepository.save(po);
    }

    public PurchaseOrder updateStatus(Long id, PurchaseOrderStatus status) {
        var po = purchaseOrderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("PO not found"));
        po.setStatus(status);
        return purchaseOrderRepository.save(po);
    }
}
