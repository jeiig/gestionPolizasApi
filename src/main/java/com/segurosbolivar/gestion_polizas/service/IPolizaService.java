package com.segurosbolivar.gestion_polizas.service;

import com.segurosbolivar.gestion_polizas.entity.PolizaEntity;
import com.segurosbolivar.gestion_polizas.entity.RiesgoEntity;
import com.segurosbolivar.gestion_polizas.model.EstadoPoliza;
import com.segurosbolivar.gestion_polizas.model.TipoPoliza;

import java.util.List;

public interface IPolizaService {

    List<PolizaEntity> listarConFiltros(TipoPoliza tipo, EstadoPoliza estado);
    PolizaEntity renovarPoliza(Long id);
    void cancelarPoliza(Long id);
    void agregarRiesgo(Long polizaId, RiesgoEntity nuevoRiesgo);
    List<RiesgoEntity> obtenerRiesgosPorPoliza(Long id);
    void cancelarRiesgo(Long id);


}
