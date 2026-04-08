package com.futuro_digital.ventas_zona.DTOs.Response;

import java.time.LocalDate;
import java.util.List;

public record VentaResponse(
        Long idVenta,
        List<String> nombresArticulos,
        List<Integer> unidadesVendidas,
        List<Double> subTotal,
        LocalDate fechaVenta,
        Double total,
        String nombreVendedor,
        String nombreUsuario
) { }
