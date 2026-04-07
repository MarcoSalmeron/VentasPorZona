package com.futuro_digital.ventas_zona.DTOs.Response;

import java.util.List;
import java.util.Set;

public record VendedorResponse(
        Long idVendedor,
        String dni,
        String nombreVendedor,
        String telefono,
        String direccion,
        Set<String> nombresZonas,
        List<VentaResponse> ventas
) { }
