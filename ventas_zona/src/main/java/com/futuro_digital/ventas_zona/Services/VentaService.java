package com.futuro_digital.ventas_zona.Services;

import com.futuro_digital.ventas_zona.DTOs.Requests.VentaRequest;
import com.futuro_digital.ventas_zona.DTOs.Response.VentaResponse;

import java.util.List;

public interface VentaService {

    VentaResponse crearVenta(VentaRequest request);

    VentaResponse buscarVenta(Long idVenta);

    List<VentaResponse> ventasLista();

    List<VentaResponse> ventasInactivas();

    void eliminarVenta(Long idVenta);

    void activarVenta(Long idVenta);
}
