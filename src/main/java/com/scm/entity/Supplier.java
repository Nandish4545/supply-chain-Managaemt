package com.scm.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(indexes = @Index(name = "idx_supplier_name", columnList = "name"))
public class Supplier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    private String contactPerson;
    private String email;
    private String phone;
    private Double onTimeDeliveryRate;
    private Double defectRate;
    private Double reliabilityScore;
    private LocalDateTime updatedAt;

    @PrePersist
    @PreUpdate
    void preSave(){
        updatedAt = LocalDateTime.now();
        var onTime = onTimeDeliveryRate == null ? 0D : onTimeDeliveryRate;
        var defect = defectRate == null ? 0D : defectRate;
        reliabilityScore = Math.max(0, Math.min(100, (onTime * 0.7) + ((100 - defect) * 0.3)));
    }
}
