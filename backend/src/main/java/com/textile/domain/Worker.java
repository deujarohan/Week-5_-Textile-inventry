package com.textile.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "workers")
@Getter
@Setter
public class Worker extends BaseEntity {
    public enum Status { AVAILABLE, ASSIGNED, OFF_DUTY }

    @Column(nullable = false, unique = true, length = 40)
    private String employeeCode;
    @Column(nullable = false, length = 160)
    private String name;
    @Column(nullable = false, length = 100)
    private String skill;
    @Column(nullable = false)
    private int capacityMinutesPerDay;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private Status status = Status.AVAILABLE;
}
