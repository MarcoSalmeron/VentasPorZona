package com.futuro_digital.ventas_zona.Repositories;

import com.futuro_digital.ventas_zona.Models.Articulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ArticuloRepository extends JpaRepository<Articulo,Long> {

    List<Articulo> findAllByActivoTrue();

    List<Articulo> findAllByActivoFalse();

    Optional<Articulo> findByIdArticuloAndActivoTrue(Long idArticulo);

    Optional<Articulo> findByIdArticuloAndActivoFalse(Long idArticulo);
}
