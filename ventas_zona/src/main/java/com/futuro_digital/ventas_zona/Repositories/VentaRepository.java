package com.futuro_digital.ventas_zona.Repositories;

import com.futuro_digital.ventas_zona.Models.User;
import com.futuro_digital.ventas_zona.Models.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VentaRepository extends JpaRepository<Venta,Long> {

    List<Venta> findAllByActivoTrue();

    List<Venta> findAllByActivoFalse();

    Optional<Venta> findByIdVentaAndActivoTrue(Long idVenta);

    Optional<Venta> findByIdVentaAndActivoFalse(Long idVenta);

    Optional<Venta> findByIdVentaAndUsuarioAndActivoTrue(Long idVenta, User usuario);

    Optional<Venta> findByIdVentaAndUsuarioAndActivoFalse(Long idVenta, User usuario);

    List<Venta> findAllByActivoTrueAndUsuario(User usuario);

    List<Venta> findAllByActivoFalseAndUsuario(User usuario);
}
