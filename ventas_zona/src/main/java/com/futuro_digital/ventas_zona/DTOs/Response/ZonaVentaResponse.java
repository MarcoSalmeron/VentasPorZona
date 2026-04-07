package com.futuro_digital.ventas_zona.DTOs.Response;

import java.util.Set;

public record ZonaVentaResponse(
        Long idZona,
        String nombreZona,
        Set<String> nombresVendedores
) { }
