package com.futuro_digital.ventas_zona.Services;

import com.futuro_digital.ventas_zona.DTOs.Requests.ArticuloRequest;
import com.futuro_digital.ventas_zona.DTOs.Response.ArticuloResponse;
import com.futuro_digital.ventas_zona.Mapper.ResponseMapper;
import com.futuro_digital.ventas_zona.Models.Articulo;
import com.futuro_digital.ventas_zona.Repositories.ArticuloRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArticuloServiceImpl implements ArticuloService {

    private final ArticuloRepository articuloRepository;

    @Override
    @Transactional
    public ArticuloResponse crearArticulo(ArticuloRequest request) {
        Articulo articulo = Articulo.builder()
                .nombreArticulo(request.nombreArticulo().toUpperCase().trim())
                .precioUnitario(request.precioUnitario())
                .cantidadAlmacen(request.cantidadAlmacen())
                .activo(true)
                .build();
        return ResponseMapper.toResponse(articuloRepository.save(articulo));
    }

    @Override
    @Transactional(readOnly = true)
    public ArticuloResponse buscarArticulo(Long idArticulo) {
        return ResponseMapper.toResponse(articuloRepository
                .findByIdArticuloAndActivoTrue(idArticulo)
                .orElseThrow(()->new EntityNotFoundException("Articulo con ID: "+idArticulo+" no encontrado!")));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ArticuloResponse> articulosLista() {
        return ResponseMapper.articuloResponseList(articuloRepository.findAllByActivoTrue());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ArticuloResponse> articulosInactivos() {
        return ResponseMapper.articuloResponseList(articuloRepository.findAllByActivoFalse());
    }

    @Override
    @Transactional
    public ArticuloResponse actualizarArticulo(ArticuloRequest request, Long idArticulo) {
        Articulo articulo = articuloRepository
                .findByIdArticuloAndActivoTrue(idArticulo)
                .orElseThrow(()->new EntityNotFoundException("Articulo con ID: "+idArticulo+" no encontrado!"));

        articulo.setNombreArticulo(request.nombreArticulo().toUpperCase().trim());
        articulo.setPrecioUnitario(request.precioUnitario());
        articulo.setCantidadAlmacen(request.cantidadAlmacen());

        return ResponseMapper.toResponse(articuloRepository.save(articulo));
    }

    @Override
    @Transactional
    public void eliminarArticulo(Long idArticulo) {
        Articulo articulo = articuloRepository
                .findByIdArticuloAndActivoTrue(idArticulo)
                .orElseThrow(()->new EntityNotFoundException("Articulo con ID: "+idArticulo+" no encontrado!"));

        articulo.setActivo(false);

        articuloRepository.save(articulo);
    }

    @Override
    @Transactional
    public void activarArticulo(Long idArticulo) {
        Articulo articulo = articuloRepository
                .findByIdArticuloAndActivoFalse(idArticulo)
                .orElseThrow(()->new EntityNotFoundException("Articulo con ID: "+idArticulo+" no encontrado!"));

        articulo.setActivo(true);

        articuloRepository.save(articulo);
    }
}
