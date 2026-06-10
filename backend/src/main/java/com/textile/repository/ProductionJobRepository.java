package com.textile.repository;

import com.textile.domain.ProductionJob;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ProductionJobRepository extends JpaRepository<ProductionJob, Long> {
    List<ProductionJob> findByStatusIn(List<ProductionJob.Status> statuses);
    long countByStatus(ProductionJob.Status status);
    List<ProductionJob> findByDueDateBetween(LocalDate from, LocalDate to);
}
