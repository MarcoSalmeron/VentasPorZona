package com.futuro_digital.ventas_zona.Services;

import com.futuro_digital.ventas_zona.DTOs.Requests.VendedorRequest;
import com.futuro_digital.ventas_zona.DTOs.Response.VendedorResponse;

import java.util.List;

public interface VendedorService {

    VendedorResponse crearVendedor(VendedorRequest request);

    VendedorResponse buscarVendedor(Long idVendedor);

    List<VendedorResponse> vendedoresLista();

    List<VendedorResponse> vendedoresInactivos();

    VendedorResponse actualizarVendedor(VendedorRequest request, Long idVendedor);

    void eliminarVendedor(Long idVendedor);

    void activarVendedor(Long idVendedor);
}
