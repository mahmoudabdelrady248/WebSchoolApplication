package com.eazybytes.eazyschool.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
public class Address extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int addressId;

    @NotBlank(message = "Address1 must not be blank")
    @Size(min = 5, message = "Address1 must be at least 5 characters long")
    @Column(length = 200, nullable = false)
    private String address1;

    @Column(length = 200)
    private String address2;

    @NotBlank(message = "City must not be blank")
    @Size(min = 5, message = "City must be at least 5 characters long")
    @Column(length = 50, nullable = false)
    private String city;

    @NotBlank(message = "State must not be blank")
    @Size(min = 5, message = "State must be at least 5 characters long")
    @Column(length = 50, nullable = false)
    private String state;

    @NotBlank(message = "Zip Code must not be blank")
    @Pattern(regexp = "^[0-9]{5}$", message = "Zip Code must be 5 digits")
    @Column(nullable = false)
    private String zipCode;
}
