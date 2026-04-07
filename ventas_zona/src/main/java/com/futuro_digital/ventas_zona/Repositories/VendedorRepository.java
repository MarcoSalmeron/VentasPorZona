package com.futuro_digital.ventas_zona.Repositories;

import com.futuro_digital.ventas_zona.Models.Vendedor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VendedorRepository extends JpaRepository<Vendedor,Long> {

    List<Vendedor> findAllByActivoTrue();

    List<Vendedor> findAllByActivoFalse();

    List<Vendedor> findAllByIdVendedorInAndActivoTrue(List<Long> idVendedor);

    Optional<Vendedor> findByIdVendedorAndActivoTrue(Long idVendedor);

    Optional<Vendedor> findByIdVendedorAndActivoFalse(Long idVendedor);
}
