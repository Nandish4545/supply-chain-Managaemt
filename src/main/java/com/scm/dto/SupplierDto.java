package com.scm.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SupplierDto {
    private Long id;
    @NotBlank
    private String name;
    private String contactPerson;
    private String email;
    private String phone;
    private Double onTimeDeliveryRate;
    private Double defectRate;
    private Double reliabilityScore;
}
