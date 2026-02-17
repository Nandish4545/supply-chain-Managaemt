package com.scm.repository;

import com.scm.entity.SupplierHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierHistoryRepository extends JpaRepository<SupplierHistory, Long> {
}
