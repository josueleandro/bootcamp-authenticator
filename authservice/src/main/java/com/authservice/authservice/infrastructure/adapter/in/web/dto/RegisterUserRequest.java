package com.acme.authservice.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class RegisterUserRequest {

    @NotBlank(message = "El nombre es obligatorio")
    public String firstName;

    @NotBlank(message = "El apellido es obligatorio")
    public String lastName;

    @Email(message = "El email debe tener formato válido")
    @NotBlank(message = "El email es obligatorio")
    public String email;

    @NotBlank(message = "La contraseña es obligatoria")
    public String password;

    @NotNull(message = "El salario es obligatorio")
    @Positive(message = "El salario debe ser un número positivo")
    public Double baseSalary;
}
