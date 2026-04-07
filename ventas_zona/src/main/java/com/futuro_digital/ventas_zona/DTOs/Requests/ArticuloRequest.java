package com.futuro_digital.ventas_zona.DTOs.Requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ArticuloRequest(
        @NotBlank(message = "El nombre del articulo no debe ir vacio...")
        String nombreArticulo,
        @NotNull(message = "El precio del articulo no debe ser nulo")
        Double precioUnitario,
        @NotNull(message = "El precio del articulo no debe ser nulo")
        Integer cantidadAlmacen
)
{ }
