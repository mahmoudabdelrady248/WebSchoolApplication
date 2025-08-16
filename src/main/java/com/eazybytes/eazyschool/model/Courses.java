package com.eazybytes.eazyschool.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import java.util.List;

@Slf4j
@Data
@Entity
public class Courses extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int courseId;

    @NotBlank(message = "Name must not be blank")
    @Size(min = 3, message = "Name must be at least 3 characters long")
    @Column(length = 100, nullable = false)
    private String name;

    @NotBlank(message = "Fees must not be blank")
    @Size(min = 2, message = "Fees must be at least 2 characters long")
    @Column(length = 10, nullable = false)
    private String fees;

    @ManyToMany(mappedBy = "courses", fetch = FetchType.EAGER)
    private List<Person> persons;
}
