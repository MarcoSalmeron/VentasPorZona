package com.futuro_digital.ventas_zona.DTOs.Requests;

import jakarta.validation.constraints.NotNull;

public record DetallesVentaRequest(
        @NotNull(message = "El ID del articulo no debe ser nulo")
        Long idArticulo,
        @NotNull(message = "La cantidad no debe ser nula")
        Integer cantidad
) { }
