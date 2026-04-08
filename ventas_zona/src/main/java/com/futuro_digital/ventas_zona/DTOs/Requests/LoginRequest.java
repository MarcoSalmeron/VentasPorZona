package com.futuro_digital.ventas_zona.DTOs.Requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @NotBlank(message = "El nombre de usuario no debe ir vacio")
        @Email(message = "Debe ser un correo valido")
        String username,
        @NotBlank(message = "El password no debe ir vacio")
        String password
) { }
