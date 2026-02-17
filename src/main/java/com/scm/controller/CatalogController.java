package com.scm.controller;

import com.scm.entity.*;
import com.scm.repository.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/catalog")
public class CatalogController {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final WarehouseRepository warehouseRepository;

    public CatalogController(ProductRepository productRepository, CategoryRepository categoryRepository, WarehouseRepository warehouseRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.warehouseRepository = warehouseRepository;
    }

    @GetMapping("/products")
    public List<Product> products() { return productRepository.findAll(); }

    @PostMapping("/products")
    public Product saveProduct(@RequestBody Product product) { return productRepository.save(product); }

    @GetMapping("/categories")
    public List<Category> categories() { return categoryRepository.findAll(); }

    @PostMapping("/categories")
    public Category saveCategory(@RequestBody Category category) { return categoryRepository.save(category); }

    @GetMapping("/warehouses")
    public List<Warehouse> warehouses() { return warehouseRepository.findAll(); }

    @PostMapping("/warehouses")
    public Warehouse saveWarehouse(@RequestBody Warehouse warehouse) { return warehouseRepository.save(warehouse); }
}
