package com.eazybytes.eazyschool.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Entity
@Table(name = "holidays")
public class Holiday extends BaseEntity{
    @Id
    @Column(length = 20)
    private String day;

    @Column(length = 100, nullable = false)
    private String reason;

    @Column(length = 20, nullable = false)
    @Enumerated(EnumType.STRING)
    private Type type;
    public enum Type{
        FESTIVAL, FEDERAL
    }
}
