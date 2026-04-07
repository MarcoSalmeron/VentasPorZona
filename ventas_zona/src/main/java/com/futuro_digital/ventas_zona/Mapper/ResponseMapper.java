package com.futuro_digital.ventas_zona.Mapper;

import com.futuro_digital.ventas_zona.DTOs.Response.ArticuloResponse;
import com.futuro_digital.ventas_zona.DTOs.Response.VendedorResponse;
import com.futuro_digital.ventas_zona.DTOs.Response.VentaResponse;
import com.futuro_digital.ventas_zona.DTOs.Response.ZonaVentaResponse;
import com.futuro_digital.ventas_zona.Models.*;

import java.util.List;

public class ResponseMapper {

    public static ArticuloResponse toResponse(Articulo articulo){
        return new ArticuloResponse(
                articulo.getIdArticulo(),
                articulo.getNombreArticulo(),
                articulo.getPrecioUnitario(),
                articulo.getCantidadAlmacen());
    }

    public static List<ArticuloResponse> articuloResponseList(List<Articulo> articulos){
        return articulos.stream().map(ResponseMapper::toResponse).toList();
    }

    public static VendedorResponse toResponse(Vendedor vendedor){
        return new VendedorResponse(
                vendedor.getIdVendedor(),
                vendedor.getDni(),
                vendedor.getNombreVendedor(),
                vendedor.getTelefono(),
                vendedor.getDireccion(),
                vendedor.getZonas().stream().map(zona -> zona.getZonaVenta().getNombreZona()).distinct().toList(),
                ventaResponseList(vendedor.getVentas()));
    }

    public static List<VendedorResponse> vendedorResponseList(List<Vendedor> vendedores){
        return vendedores.stream().map(ResponseMapper::toResponse).toList();
    }

    public static VentaResponse toResponse(Venta venta){
        return new VentaResponse(
                venta.getIdVenta(),
                venta.getDetalles().stream().map(d->d.getArticulo().getNombreArticulo()).toList(),
                venta.getDetalles().stream().map(DetallesVenta::getUnidadesVendidas).toList(),
                venta.getFechaVenta(),
                venta.getVendedor().getNombreVendedor());
    }

    public static List<VentaResponse> ventaResponseList(List<Venta> ventas){
        return ventas.stream().map(ResponseMapper::toResponse).toList();
    }

    public static ZonaVentaResponse toResponse(ZonaVenta zonaVenta){
        if(zonaVenta.getVendedores() == null || zonaVenta.getVendedores().isEmpty()) {
            return new ZonaVentaResponse(
                    zonaVenta.getIdZonaVenta(),
                    zonaVenta.getNombreZona(),
                    null
            );
        }
        return new ZonaVentaResponse(
                zonaVenta.getIdZonaVenta(),
                zonaVenta.getNombreZona(),
                zonaVenta.getVendedores().stream().map(v->v.getVendedor().getNombreVendedor()).toList());
    }

    public static List<ZonaVentaResponse> zonaVentaResponseList(List<ZonaVenta> zonaVentas){
        return zonaVentas.stream().map(ResponseMapper::toResponse).toList();
    }
}
