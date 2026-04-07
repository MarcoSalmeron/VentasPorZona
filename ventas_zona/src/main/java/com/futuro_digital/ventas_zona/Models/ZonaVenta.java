package com.futuro_digital.ventas_zona.Models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "ZONAVENTAS")
public class ZonaVenta implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_zona_venta")
    private Long idZonaVenta;

    @Column(nullable = false, unique = true)
    private String nombreZona;

    @Column(nullable = false)
    private Boolean activo;

    @OneToMany(mappedBy = "zonaVenta", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<VendedorZona> vendedores = new ArrayList<>();
}
