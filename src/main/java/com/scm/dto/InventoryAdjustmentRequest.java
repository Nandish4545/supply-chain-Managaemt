package com.scm.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InventoryAdjustmentRequest {
    @NotNull
    private Long productId;
    @NotNull
    private Long warehouseId;
    @NotNull
    private Integer delta;
    private String reason;
}
