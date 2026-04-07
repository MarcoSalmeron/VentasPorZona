package com.futuro_digital.ventas_zona.Services;

import com.futuro_digital.ventas_zona.DTOs.Requests.ZonaVentaRequest;
import com.futuro_digital.ventas_zona.DTOs.Response.ZonaVentaResponse;

import java.util.List;

public interface ZonaVentaService {

    ZonaVentaResponse crearZonaVenta(ZonaVentaRequest request);

    List<ZonaVentaResponse> zonaVentaLista();

    List<ZonaVentaResponse> zonaVentasInactivas();

    ZonaVentaResponse buscarZonaVenta(Long idZonaVenta);

    ZonaVentaResponse actualizarZonaVenta(ZonaVentaRequest request, Long idZonaVenta);

    void eliminarZonaVenta(Long id);

    void activarZonaVenta(Long idZonaVenta);
}
