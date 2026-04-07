package com.futuro_digital.ventas_zona.DTOs.Requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record VendedorRequest(
        @NotBlank(message = "El DNI no debe ser nulo")
        String dni,
        @NotBlank(message = "El Nombre del vendedor no debe ir vacio")
        String nombreVendedor,
        @NotBlank(message = "El Telefono no debe ir vacio")
        String telefono,
        @NotBlank(message = "La direccion no debe ir vacia")
        String direccion,
        @NotNull(message = "El ID de la zona no debe ser nulo")
        Long idZona
) { }
