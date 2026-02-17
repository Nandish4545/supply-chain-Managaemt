package com.scm.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class PurchaseOrderRequest {
    @NotNull
    private Long supplierId;
    @NotNull
    private List<Item> items;

    @Data
    public static class Item {
        private Long productId;
        private Integer quantity;
        private Double unitPrice;
    }
}
