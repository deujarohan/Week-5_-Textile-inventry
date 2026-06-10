package com.textile.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "production_jobs")
@Getter
@Setter
public class ProductionJob extends BaseEntity {
    public enum Status { QUEUED, SCHEDULED, IN_PROGRESS, BLOCKED, COMPLETED }

    @Column(nullable = false, unique = true, length = 40)
    private String jobNumber;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private CustomerOrder order;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "worker_id")
    private Worker assignedWorker;
    @Column(nullable = false)
    private int estimatedMinutes;
    @Column(nullable = false)
    private LocalDate dueDate;
    @Column
    private Integer scheduleSequence;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private Status status = Status.QUEUED;
}
