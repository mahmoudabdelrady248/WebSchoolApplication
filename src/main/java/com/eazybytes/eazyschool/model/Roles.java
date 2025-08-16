package com.eazybytes.eazyschool.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Roles extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int roleId;

    @Column(length = 50, nullable = false)
    private String roleName;
}
