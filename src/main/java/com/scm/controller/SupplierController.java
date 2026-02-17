package com.scm.controller;

import com.scm.dto.SupplierDto;
import com.scm.entity.Supplier;
import com.scm.service.SupplierService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {
    private final SupplierService supplierService;

    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    @GetMapping
    public Page<Supplier> list(@RequestParam(required = false) String name,
                               @RequestParam(defaultValue = "0") int page,
                               @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return supplierService.list(name, pageable);
    }

    @PostMapping
    public Supplier create(@RequestBody @Valid SupplierDto dto) { return supplierService.create(dto); }

    @PutMapping("/{id}")
    public Supplier update(@PathVariable Long id, @RequestBody @Valid SupplierDto dto) { return supplierService.update(id, dto); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { supplierService.delete(id); }
}
