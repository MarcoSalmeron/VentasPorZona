package com.futuro_digital.ventas_zona.Services;

import com.futuro_digital.ventas_zona.DTOs.Requests.VentaRequest;
import com.futuro_digital.ventas_zona.DTOs.Response.VentaResponse;
import com.futuro_digital.ventas_zona.Models.User;

import java.util.List;

public interface VentaService {

    VentaResponse crearVenta(VentaRequest request, User user);

    VentaResponse buscarVenta(Long idVenta);

    VentaResponse buscarVentaUsuario(Long idVenta, User user);

    List<VentaResponse> ventasLista();

    List<VentaResponse> ventasListaUsuario(User user);

    List<VentaResponse> ventasInactivas();

    List<VentaResponse> ventasInactivasUsuario(User user);

    void eliminarVenta(Long idVenta);

    void activarVenta(Long idVenta);

    void eliminarVentaUsuario(Long idVenta, User user);

    void activarVentaUsuario(Long idVenta, User user);
}
