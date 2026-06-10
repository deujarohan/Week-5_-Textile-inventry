package com.textile.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "fabric_inventory")
@Getter
@Setter
public class FabricItem extends BaseEntity {
    @Column(nullable = false, unique = true, length = 50)
    private String sku;
    @Column(nullable = false, length = 160)
    private String name;
    @Column(nullable = false, length = 80)
    private String color;
    @Column(nullable = false, length = 80)
    private String material;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal quantityMeters;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal reorderLevel;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal unitCost;
}
