package com.futuro_digital.ventas_zona.DTOs.Response;

public record ArticuloResponse(
        Long idArticulo,
        String nombreArticulo,
        Double precioUnitario,
        Integer cantidadAlmacen
) { }
