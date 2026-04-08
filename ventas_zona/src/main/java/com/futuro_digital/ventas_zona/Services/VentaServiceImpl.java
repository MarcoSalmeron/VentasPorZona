package com.futuro_digital.ventas_zona.Services;

import com.futuro_digital.ventas_zona.DTOs.Requests.DetallesVentaRequest;
import com.futuro_digital.ventas_zona.DTOs.Requests.VentaRequest;
import com.futuro_digital.ventas_zona.DTOs.Response.VentaResponse;
import com.futuro_digital.ventas_zona.Mapper.ResponseMapper;
import com.futuro_digital.ventas_zona.Models.*;
import com.futuro_digital.ventas_zona.Repositories.ArticuloRepository;
import com.futuro_digital.ventas_zona.Repositories.VendedorRepository;
import com.futuro_digital.ventas_zona.Repositories.VentaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VentaServiceImpl implements VentaService {

    private final VentaRepository ventaRepository;

    private final VendedorRepository vendedorRepository;

    private final ArticuloRepository articuloRepository;

    @Override
    @Transactional
    public VentaResponse crearVenta(VentaRequest request, User user) {
        Vendedor vendedor = vendedorRepository
                .findByIdVendedorAndActivoTrue(request.idVendedor())
                .orElseThrow(()->new EntityNotFoundException("Vendedor con ID: "+request.idVendedor()+" no encontrado!"));

        Venta venta = Venta.builder()
                .fechaVenta(LocalDate.now())
                .vendedor(vendedor)
                .usuario(user)
                .activo(true)
                .build();

        for (DetallesVentaRequest detalleReq : request.detalles()) {
            Articulo articulo = articuloRepository
                    .findByIdArticuloAndActivoTrue(detalleReq.idArticulo())
                    .orElseThrow(()->new EntityNotFoundException("Artículo con ID: " + detalleReq.idArticulo() + " no encontrado!"));

            Integer cantidad = detalleReq.cantidad();
            if (cantidad <= 0)
                throw new IllegalArgumentException("La cantidad solicitada es inválida!");
            if (articulo.getCantidadAlmacen() < cantidad)
                throw new IllegalArgumentException("Stock insuficiente para el artículo: " + articulo.getNombreArticulo());

            articulo.setCantidadAlmacen(articulo.getCantidadAlmacen() - cantidad);
            if (articulo.getCantidadAlmacen() <= 0) articulo.setActivo(false);

            DetallesVenta detalle = DetallesVenta.builder()
                            .venta(venta)
                            .articulo(articulo)
                            .unidadesVendidas(cantidad)
                            .total(articulo.getPrecioUnitario() * cantidad)
                            .build();

            venta.getDetalles().add(detalle);
            articulo.getDetalles().add(detalle);
        }

        return ResponseMapper.toResponse(ventaRepository.save(venta));
    }

    @Override
    @Transactional(readOnly = true)
    public VentaResponse buscarVenta(Long idVenta) {
        return ResponseMapper.toResponse(ventaRepository
                .findByIdVentaAndActivoTrue(idVenta)
                .orElseThrow(()->new EntityNotFoundException("Venta con ID: "+idVenta+" no encontrado!")));
    }

    @Override
    @Transactional(readOnly = true)
    public VentaResponse buscarVentaUsuario(Long idVenta, User user) {
        return ResponseMapper.toResponse(ventaRepository
                .findByIdVentaAndUsuarioAndActivoTrue(idVenta, user)
                .orElseThrow(()->new EntityNotFoundException("Venta con ID: "+idVenta+" no encontrado!")));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VentaResponse> ventasLista() {
        return ResponseMapper.ventaResponseList(ventaRepository.findAllByActivoTrue());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VentaResponse> ventasListaUsuario(User user) {
        return ResponseMapper.ventaResponseList(ventaRepository.findAllByActivoTrueAndUsuario(user));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VentaResponse> ventasInactivas() {
        return ResponseMapper.ventaResponseList(ventaRepository.findAllByActivoFalse());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VentaResponse> ventasInactivasUsuario(User user) {
        return ResponseMapper.ventaResponseList(ventaRepository.findAllByActivoFalseAndUsuario(user));
    }

    @Override
    @Transactional
    public void eliminarVenta(Long idVenta) {
        Venta venta = ventaRepository
                .findByIdVentaAndActivoTrue(idVenta)
                .orElseThrow(()->new EntityNotFoundException("Venta con ID: "+idVenta+" no encontrado!"));

        venta.setActivo(false);

        ventaRepository.save(venta);
    }

    @Override
    @Transactional
    public void activarVenta(Long idVenta) {
        Venta venta = ventaRepository
                .findByIdVentaAndActivoFalse(idVenta)
                .orElseThrow(()->new EntityNotFoundException("Venta con ID: "+idVenta+" no encontrado!"));

        venta.setActivo(true);

        ventaRepository.save(venta);
    }

    @Override
    @Transactional
    public void eliminarVentaUsuario(Long idVenta, User user) {
        Venta venta = ventaRepository
                .findByIdVentaAndUsuarioAndActivoTrue(idVenta, user)
                .orElseThrow(()->new EntityNotFoundException("Venta con ID: "+idVenta+" no encontrado!"));

        venta.setActivo(false);

        ventaRepository.save(venta);
    }

    @Override
    @Transactional
    public void activarVentaUsuario(Long idVenta, User user) {
        Venta venta = ventaRepository
                .findByIdVentaAndUsuarioAndActivoFalse(idVenta, user)
                .orElseThrow(()->new EntityNotFoundException("Venta con ID: "+idVenta+" no encontrado!"));

        venta.setActivo(true);

        ventaRepository.save(venta);
    }
}
