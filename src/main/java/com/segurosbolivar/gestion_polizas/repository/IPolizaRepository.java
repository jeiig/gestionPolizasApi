package com.segurosbolivar.gestion_polizas.repository;

import com.segurosbolivar.gestion_polizas.entity.PolizaEntity;
import com.segurosbolivar.gestion_polizas.model.EstadoPoliza;
import com.segurosbolivar.gestion_polizas.model.TipoPoliza;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IPolizaRepository extends JpaRepository<PolizaEntity, Long> {

    List<PolizaEntity> findByTipoAndEstado(TipoPoliza tipo, EstadoPoliza estado);


    List<PolizaEntity> findByTipo(TipoPoliza tipo);
    List<PolizaEntity> findByEstado(EstadoPoliza estado);
}
