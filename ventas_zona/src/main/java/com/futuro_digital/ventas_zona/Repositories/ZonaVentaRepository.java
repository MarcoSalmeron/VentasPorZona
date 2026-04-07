package com.futuro_digital.ventas_zona.Repositories;

import com.futuro_digital.ventas_zona.Models.ZonaVenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ZonaVentaRepository extends JpaRepository<ZonaVenta, Long> {

    Optional<ZonaVenta> findByNombreZona(String nombreZona);

    List<ZonaVenta> findAllByActivoTrue();

    List<ZonaVenta> findAllByActivoFalse();

    List<ZonaVenta> findAllByIdZonaVentaInAndActivoTrue(List<Long> idZonaVenta);

    Optional<ZonaVenta> findByIdZonaVentaAndActivoTrue(Long idZonaVenta);

    Optional<ZonaVenta> findByIdZonaVentaAndActivoFalse(Long idZonaVenta);
}
