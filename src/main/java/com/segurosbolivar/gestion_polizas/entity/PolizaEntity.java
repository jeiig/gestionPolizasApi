package com.segurosbolivar.gestion_polizas.entity;


import com.segurosbolivar.gestion_polizas.model.EstadoPoliza;
import com.segurosbolivar.gestion_polizas.model.TipoPoliza;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "polizas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PolizaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numeroPoliza;

    @Enumerated(EnumType.STRING)
    private TipoPoliza tipo;

    @Enumerated(EnumType.STRING)
    private EstadoPoliza estado;

    private Double valorCanon;
    private Double valorPrima;


    @OneToMany(mappedBy = "poliza", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RiesgoEntity> riesgos = new ArrayList<>();
}
