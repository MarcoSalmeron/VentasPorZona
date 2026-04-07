package com.futuro_digital.ventas_zona.Services;

import com.futuro_digital.ventas_zona.DTOs.Requests.ArticuloRequest;
import com.futuro_digital.ventas_zona.DTOs.Response.ArticuloResponse;

import java.util.List;

public interface ArticuloService {

    ArticuloResponse crearArticulo(ArticuloRequest request);

    ArticuloResponse buscarArticulo(Long idArticulo);

    List<ArticuloResponse> articulosLista();

    List<ArticuloResponse> articulosInactivos();

    ArticuloResponse actualizarArticulo(ArticuloRequest request, Long idArticulo);

    void eliminarArticulo(Long idArticulo);

    void activarArticulo(Long idArticulo);
}
