package com.futuro_digital.ventas_zona.DTOs.Requests;

import jakarta.validation.constraints.NotNull;

import java.util.List;

public record VentaRequest(
        @NotNull(message = "El ID del vendedor no debe ser nulo")
        Long idVendedor,
        @NotNull(message = "Los detalles de la venta no deben ser nulos")
        List<DetallesVentaRequest> detalles
) { }
