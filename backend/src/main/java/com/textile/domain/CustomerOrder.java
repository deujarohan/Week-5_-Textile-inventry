package com.textile.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "orders")
@Getter
@Setter
public class CustomerOrder extends BaseEntity {
    public enum Status { DRAFT, CONFIRMED, IN_PRODUCTION, COMPLETED, CANCELLED }

    @Column(nullable = false, unique = true, length = 40)
    private String orderNumber;
    @Column(nullable = false, length = 160)
    private String customerName;
    @Column(nullable = false)
    private LocalDate dueDate;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal totalAmount;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private Status status = Status.DRAFT;
    @Column(length = 1000)
    private String notes;
}
