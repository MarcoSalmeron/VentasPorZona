package com.futuro_digital.ventas_zona.Models;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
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
    @EqualsAndHashCode.Include
    private Long idZonaVenta;

    @Column(nullable = false, unique = true)
    private String nombreZona;

    @Column(nullable = false)
    private Boolean activo;

    @OneToMany(mappedBy = "zonaVenta", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private Set<VendedorZona> vendedores = new HashSet<>();
}
