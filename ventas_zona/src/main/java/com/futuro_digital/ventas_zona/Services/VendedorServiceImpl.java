package com.futuro_digital.ventas_zona.Services;

import com.futuro_digital.ventas_zona.DTOs.Requests.VendedorRequest;
import com.futuro_digital.ventas_zona.DTOs.Response.VendedorResponse;
import com.futuro_digital.ventas_zona.Mapper.ResponseMapper;
import com.futuro_digital.ventas_zona.Models.Vendedor;
import com.futuro_digital.ventas_zona.Models.VendedorZona;
import com.futuro_digital.ventas_zona.Models.ZonaVenta;
import com.futuro_digital.ventas_zona.Repositories.VendedorRepository;
import com.futuro_digital.ventas_zona.Repositories.ZonaVentaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VendedorServiceImpl implements VendedorService {

    private final VendedorRepository vendedorRepository;

    private final ZonaVentaRepository zonaVentaRepository;

    /**
     * Crear Vendedor verificando existencia de las Zonas de Ventas
     * @param request DTO del vendedor
     * @return response DTO del vendedor
     */
    @Override
    @Transactional
    public VendedorResponse crearVendedor(VendedorRequest request) {

        List<ZonaVenta> zonasVentas = zonaVentaRepository
                .findAllByIdZonaVentaInAndActivoTrue(request.idZona());

        if (zonasVentas.size() != request.idZona().size())
            throw new EntityNotFoundException("No se encontraron todas las zonas de venta!");

        Vendedor vendedor = Vendedor.builder()
                .dni(request.dni().trim())
                .nombreVendedor(request.nombreVendedor().toUpperCase().trim())
                .telefono(request.telefono().trim())
                .direccion(request.direccion().trim())
                .activo(true)
                .build();

        vendedor.getZonas().clear();

        for (ZonaVenta zonaVenta : zonasVentas) {
            VendedorZona vz = VendedorZona.builder()
                    .vendedor(vendedor)
                    .zonaVenta(zonaVenta)
                    .build();

            vendedor.getZonas().add(vz);
            zonaVenta.getVendedores().add(vz);
        }

        return ResponseMapper.toResponse(vendedorRepository.save(vendedor));
    }

    /**
     * Buscar Vendedor por ID
     * @param idVendedor
     * @return response DTO del vendedor
     */
    @Override
    @Transactional(readOnly = true)
    public VendedorResponse buscarVendedor(Long idVendedor) {
        return ResponseMapper.toResponse(vendedorRepository
                .findByIdVendedorAndActivoTrue(idVendedor)
                .orElseThrow(()->new EntityNotFoundException("Vendedor con ID: "+idVendedor+" no encontrado!")));
    }

    /**
     * Mostrar todos los vendedores activos
     * @return response list DTO de vendedores activos
     */
    @Override
    @Transactional(readOnly = true)
    public List<VendedorResponse> vendedoresLista() {
        return ResponseMapper.vendedorResponseList(vendedorRepository.findAllByActivoTrue());
    }

    /**
     * Mostrar todos los vendedores inactivos
     * @return response list DTO de vendedores inactivos
     */
    @Override
    @Transactional(readOnly = true)
    public List<VendedorResponse> vendedoresInactivos() {
        return ResponseMapper.vendedorResponseList(vendedorRepository.findAllByActivoFalse());
    }

    /**
     * Actualizar informacion personal del vendedor y actualizar la zona de ventas asiganada
     * @param request DTO del vendedor
     * @param idVendedor vendedor a buscar
     * @return response DTO del vendedor
     */
    @Override
    @Transactional
    public VendedorResponse actualizarVendedor(VendedorRequest request, Long idVendedor) {

        Vendedor vendedor = vendedorRepository
                .findByIdVendedorAndActivoTrue(idVendedor)
                .orElseThrow(() -> new EntityNotFoundException("Vendedor con ID: " + idVendedor + " no encontrado!"));

        List<ZonaVenta> zonasVentas = zonaVentaRepository
                .findAllByIdZonaVentaInAndActivoTrue(request.idZona());

        if (zonasVentas.size() != request.idZona().size())
            throw new EntityNotFoundException("No se encontraron todas las zonas de venta!");

        vendedor.setDni(request.dni().trim());
        vendedor.setNombreVendedor(request.nombreVendedor().toUpperCase().trim());
        vendedor.setTelefono(request.telefono().trim());
        vendedor.setDireccion(request.direccion().trim());

        vendedor.getZonas().clear();

        for (ZonaVenta zonaVenta : zonasVentas) {
            VendedorZona vz = VendedorZona.builder()
                    .vendedor(vendedor)
                    .zonaVenta(zonaVenta)
                    .build();

            vendedor.getZonas().add(vz);
            zonaVenta.getVendedores().add(vz);
        }

        return ResponseMapper.toResponse(vendedorRepository.save(vendedor));
    }

    /**
     * Eliminado logico del vendedor
     * @param idVendedor
     */
    @Override
    @Transactional
    public void eliminarVendedor(Long idVendedor) {
        Vendedor vendedor = vendedorRepository
                .findByIdVendedorAndActivoTrue(idVendedor)
                .orElseThrow(()->new EntityNotFoundException("Vendedor con ID: "+idVendedor+" no encontrado!"));

        vendedor.setActivo(false);

        vendedorRepository.save(vendedor);
    }

    /**
     * Activar bandera en Vendedor
     * @param idVendedor
     */
    @Override
    @Transactional
    public void activarVendedor(Long idVendedor) {
        Vendedor vendedor = vendedorRepository
                .findByIdVendedorAndActivoFalse(idVendedor)
                .orElseThrow(()->new EntityNotFoundException("Vendedor con ID: "+idVendedor+" no encontrado!"));

        vendedor.setActivo(true);

        vendedorRepository.save(vendedor);
    }
}
