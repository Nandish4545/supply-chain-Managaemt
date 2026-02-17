package com.scm.service;

import com.scm.dto.SupplierDto;
import com.scm.entity.Supplier;
import com.scm.entity.SupplierHistory;
import com.scm.exception.ResourceNotFoundException;
import com.scm.repository.SupplierHistoryRepository;
import com.scm.repository.SupplierRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class SupplierService {
    private final SupplierRepository supplierRepository;
    private final SupplierHistoryRepository historyRepository;

    public SupplierService(SupplierRepository supplierRepository, SupplierHistoryRepository historyRepository) {
        this.supplierRepository = supplierRepository;
        this.historyRepository = historyRepository;
    }

    public Page<Supplier> list(String name, Pageable pageable) {
        Specification<Supplier> spec = (root, query, cb) -> name == null ? cb.conjunction() : cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
        return supplierRepository.findAll(spec, pageable);
    }

    public Supplier create(SupplierDto dto) {
        Supplier supplier = Supplier.builder()
                .name(dto.getName())
                .contactPerson(dto.getContactPerson())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .onTimeDeliveryRate(dto.getOnTimeDeliveryRate())
                .defectRate(dto.getDefectRate())
                .build();
        Supplier saved = supplierRepository.save(supplier);
        historyRepository.save(SupplierHistory.builder().supplier(saved).changeSummary("Supplier created").build());
        return saved;
    }

    public Supplier update(Long id, SupplierDto dto) {
        Supplier supplier = supplierRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Supplier not found"));
        supplier.setName(dto.getName());
        supplier.setContactPerson(dto.getContactPerson());
        supplier.setEmail(dto.getEmail());
        supplier.setPhone(dto.getPhone());
        supplier.setOnTimeDeliveryRate(dto.getOnTimeDeliveryRate());
        supplier.setDefectRate(dto.getDefectRate());
        Supplier saved = supplierRepository.save(supplier);
        historyRepository.save(SupplierHistory.builder().supplier(saved).changeSummary("Supplier updated").build());
        return saved;
    }

    public void delete(Long id) {
        supplierRepository.deleteById(id);
    }
}
