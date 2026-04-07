package com.futuro_digital.ventas_zona.DTOs.Response;

import java.util.List;

public record VendedorResponse(
        Long idVendedor,
        String dni,
        String nombreVendedor,
        String telefono,
        String direccion,
        List<String> nombresZonas,
        List<VentaResponse> ventas
) { }
