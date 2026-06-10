package com.textile.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "roles")
@Getter
@Setter
public class Role extends BaseEntity {
    public enum Name { ADMIN, MANAGER, WORKER }

    @Column(nullable = false, unique = true, length = 30)
    private String name;
}
