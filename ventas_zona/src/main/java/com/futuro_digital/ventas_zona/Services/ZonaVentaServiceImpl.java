package com.futuro_digital.ventas_zona.Services;

import com.futuro_digital.ventas_zona.DTOs.Requests.ZonaVentaRequest;
import com.futuro_digital.ventas_zona.DTOs.Response.ZonaVentaResponse;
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
public class ZonaVentaServiceImpl implements ZonaVentaService {

    private final ZonaVentaRepository zonaVentaRepository;

    private final VendedorRepository vendedorRepository;

    @Override
    @Transactional
    public ZonaVentaResponse crearZonaVenta(ZonaVentaRequest request) {
        if(zonaVentaRepository.findByNombreZona(request.nombreZona().toUpperCase().trim()).isPresent())
            throw new IllegalArgumentException("Zona de Ventas con Nombre: "+request.nombreZona()+" ya existente!");

        ZonaVenta zonaVenta = ZonaVenta.builder()
                .nombreZona(request.nombreZona().toUpperCase().trim())
                .activo(true)
                .build();

        if (request.idVendedores() == null || request.idVendedores().isEmpty())
            return ResponseMapper.toResponse(zonaVentaRepository.save(zonaVenta));

        List<Vendedor> vendedores = vendedorRepository.findAllById(request.idVendedores());
        if (vendedores.size() != request.idVendedores().size())
            throw new EntityNotFoundException("No se encontraron todos los vendedores!");

        for (Vendedor vendedor : vendedores) {
            VendedorZona vz = VendedorZona.builder()
                    .zonaVenta(zonaVenta)
                    .vendedor(vendedor)
                    .build();

            zonaVenta.getVendedores().add(vz);
            vendedor.getZonas().add(vz);
        }

        return ResponseMapper.toResponse(zonaVentaRepository.save(zonaVenta));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ZonaVentaResponse> zonaVentaLista() {
        return ResponseMapper.zonaVentaResponseList(zonaVentaRepository.findAllByActivoTrue());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ZonaVentaResponse> zonaVentasInactivas() {
        return ResponseMapper.zonaVentaResponseList(zonaVentaRepository.findAllByActivoFalse());
    }

    @Override
    @Transactional(readOnly = true)
    public ZonaVentaResponse buscarZonaVenta(Long idZonaVenta) {
        return ResponseMapper.toResponse(zonaVentaRepository
                .findByIdZonaVentaAndActivoTrue(idZonaVenta)
                .orElseThrow(()->new EntityNotFoundException("Zona de Ventas con ID: "+idZonaVenta+" no encontrado!")));
    }

    @Override
    @Transactional
    public ZonaVentaResponse actualizarZonaVenta(ZonaVentaRequest request, Long idZonaVenta) {
        ZonaVenta zonaVenta = zonaVentaRepository
                .findByIdZonaVentaAndActivoTrue(idZonaVenta)
                .orElseThrow(() -> new EntityNotFoundException("Zona de Ventas con ID: "+idZonaVenta+" no encontrado!"));

        zonaVenta.setNombreZona(request.nombreZona().toUpperCase().trim());

        if (request.idVendedores() == null || request.idVendedores().isEmpty()) {
            return ResponseMapper.toResponse(zonaVentaRepository.save(zonaVenta));
        }

        List<Vendedor> vendedores = vendedorRepository.findAllById(request.idVendedores());

        if (vendedores.size() != request.idVendedores().size()) throw new EntityNotFoundException("No se encontraron todos los vendedores");

        zonaVenta.getVendedores().clear();

        for (Vendedor vendedor : vendedores) {
            VendedorZona vz = new VendedorZona();
            vz.setZonaVenta(zonaVenta);
            vz.setVendedor(vendedor);

            zonaVenta.getVendedores().add(vz);
            vendedor.getZonas().add(vz);
        }
        return ResponseMapper.toResponse(zonaVentaRepository.save(zonaVenta));
    }

    @Override
    @Transactional
    public void eliminarZonaVenta(Long idZonaVenta) {
        ZonaVenta zonaVenta = zonaVentaRepository
                .findByIdZonaVentaAndActivoTrue(idZonaVenta)
                .orElseThrow(()->new EntityNotFoundException("Zona de Ventas con ID: "+idZonaVenta+" no encontrado!"));

        zonaVenta.setActivo(false);

        zonaVentaRepository.save(zonaVenta);
    }

    @Override
    @Transactional
    public void activarZonaVenta(Long idZonaVenta) {
        ZonaVenta zonaVenta = zonaVentaRepository
                .findByIdZonaVentaAndActivoFalse(idZonaVenta)
                .orElseThrow(()->new EntityNotFoundException("Zona de Ventas con ID: "+idZonaVenta+" no encontrado!"));

        zonaVenta.setActivo(true);

        zonaVentaRepository.save(zonaVenta);
    }
}
