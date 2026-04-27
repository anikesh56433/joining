package com.crud.operation.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "EmployeeTable")
@Data
@Setter
@Getter
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "EmployeeName")
    @NotBlank(message = "Name cannot be blank")
    private String name;

    @NotBlank(message = "Mobile number cannot be blank")
    @Size(min = 10, max = 10, message = "Mobile must be 10 digits")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Enter valid mobile number")
    private String mobileNumber;

    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Enter valid email address")
    private String emailId;

    @NotBlank(message = "Address cannot be blank")
    private String address;

    // Getters and Setters
}