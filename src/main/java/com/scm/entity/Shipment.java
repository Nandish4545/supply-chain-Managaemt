package com.scm.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Shipment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne(optional = false)
    private CustomerOrder orderRef;
    @Column(nullable = false, unique = true)
    private String trackingId;
    @Enumerated(EnumType.STRING)
    private ShipmentStatus status;
    private String carrier;
    private LocalDate estimatedDelivery;
    private LocalDateTime updatedAt;

    @PrePersist
    @PreUpdate
    void preSave() {
        updatedAt = LocalDateTime.now();
        if (trackingId == null) {
            trackingId = "TRK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        }
        if (estimatedDelivery == null) {
            estimatedDelivery = LocalDate.now().plusDays(5);
        }
    }
}
