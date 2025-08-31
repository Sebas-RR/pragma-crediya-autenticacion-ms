package com.pragma.crediya.autenticacion.user.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class RegisterUserReqDTO {

    @NotBlank(message = "name is required")
    private String name;

    @NotBlank(message = "lastName is required")
    private String lastName;

    @NotNull(message = "birthDate is required")
    @Past(message = "birthDate must be in the past")
    private LocalDate birthDate;

    @NotBlank(message = "address is required")
    private String address;

    @NotBlank(message = "phone is required")
    private String phone;

    @NotBlank(message = "email is required")
    @Email(message = "email must be valid")
    private String email;

    @NotNull(message = "baseSalary is required")
    @Min(value = 0, message = "baseSalary cannot be less than 0")
    @Max(value = 150000000, message = "baseSalary cannot be greater than 150000000")
    private Double baseSalary;
}

