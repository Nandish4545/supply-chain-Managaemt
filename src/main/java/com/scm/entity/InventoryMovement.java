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
public class InventoryMovement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    private Inventory inventory;
    private Integer delta;
    private String reason;
    private LocalDateTime createdAt;

    @PrePersist
    void prePersist(){ createdAt = LocalDateTime.now(); }
}
