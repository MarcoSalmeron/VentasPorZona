package com.futuro_digital.ventas_zona.DTOs.Response;

import java.util.List;

public record ZonaVentaResponse(
        Long idZona,
        String nombreZona,
        List<String> nombresVendedores
) { }
