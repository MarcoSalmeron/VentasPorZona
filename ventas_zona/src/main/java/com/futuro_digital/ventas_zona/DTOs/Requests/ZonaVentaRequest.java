package com.futuro_digital.ventas_zona.DTOs.Requests;

import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record ZonaVentaRequest(
        @NotBlank(message = "El nombre de la zona de ventas no debe ir vacio")
        String nombreZona,
        List<Long> idVendedores
) { }
