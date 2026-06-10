package com.textile.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "cut_plans")
@Getter
@Setter
public class CutPlan extends BaseEntity {
    @Column(nullable = false, unique = true, length = 40)
    private String planNumber;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal rollLength;
    @Column(nullable = false)
    private int rollsUsed;
    @Column(nullable = false, precision = 7, scale = 3)
    private BigDecimal wastePercentage;
    @Lob
    @Column(nullable = false)
    private String allocationJson;
}
