package com.segurosbolivar.gestion_polizas.service.impl;

import com.segurosbolivar.gestion_polizas.client.CoreClient;
import com.segurosbolivar.gestion_polizas.entity.PolizaEntity;
import com.segurosbolivar.gestion_polizas.entity.RiesgoEntity;
import com.segurosbolivar.gestion_polizas.exception.BusinessException;
import com.segurosbolivar.gestion_polizas.model.EstadoPoliza;
import com.segurosbolivar.gestion_polizas.model.TipoPoliza;
import com.segurosbolivar.gestion_polizas.repository.IPolizaRepository;
import com.segurosbolivar.gestion_polizas.repository.IRiesgoRepository;
import com.segurosbolivar.gestion_polizas.service.IPolizaService;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class PolizaServiceImpl implements IPolizaService {

    private final IPolizaRepository polizaRepository;
    private final IRiesgoRepository riesgoRepository;
    private final CoreClient coreClient;

    private static final Double IPC = 0.05;

    @Override
    @Transactional(readOnly = true)
    public List<PolizaEntity> listarConFiltros(TipoPoliza tipo, EstadoPoliza estado) {
        if (tipo != null && estado != null) return polizaRepository.findByTipoAndEstado(tipo, estado);
        if (tipo != null) return polizaRepository.findByTipo(tipo);
        if (estado != null) return polizaRepository.findByEstado(estado);
        return polizaRepository.findAll();
    }

    @Override
    @Transactional
    public PolizaEntity renovarPoliza(Long id) {
        PolizaEntity poliza = polizaRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Póliza no encontrada"));

        if (poliza.getEstado() == EstadoPoliza.CANCELADA) {
            throw new BusinessException("No se puede renovar una póliza CANCELADA");
        }

        double nuevoCanon = poliza.getValorCanon() * (1 + IPC);
        poliza.setValorCanon(nuevoCanon);
        poliza.setValorPrima(nuevoCanon * 12);
        poliza.setEstado(EstadoPoliza.RENOVADA);

        PolizaEntity guardada = polizaRepository.save(poliza);

        // Notificamos al CORE Mock
        coreClient.enviarEventoCore(guardada.getId(), "ACTUALIZACION");

        return guardada;
    }

    @Override
    @Transactional
    public void cancelarPoliza(Long id) {
        PolizaEntity poliza = polizaRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Póliza no encontrada"));

        poliza.setEstado(EstadoPoliza.CANCELADA);

        // Regla: Cancelar todos sus riesgos en cascada
        if (poliza.getRiesgos() != null) {
            poliza.getRiesgos().forEach(r -> r.setEstado("CANCELADO"));
        }

        polizaRepository.save(poliza);
        coreClient.enviarEventoCore(id, "CANCELACION_TOTAL");
    }

    @Override
    @Transactional
    public void agregarRiesgo(Long polizaId, RiesgoEntity nuevoRiesgo) {
        PolizaEntity poliza = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new BusinessException("Póliza no encontrada"));

        // Regla: Validación de tipo de póliza
        if (poliza.getTipo() == TipoPoliza.INDIVIDUAL && !poliza.getRiesgos().isEmpty()) {
            throw new BusinessException("Póliza Individual ya tiene el máximo de riesgos (1)");
        }

        nuevoRiesgo.setPoliza(poliza);
        nuevoRiesgo.setEstado("ACTIVO");
        poliza.getRiesgos().add(nuevoRiesgo);
        polizaRepository.save(poliza);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RiesgoEntity> obtenerRiesgosPorPoliza(Long id) {
        PolizaEntity poliza = polizaRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Póliza no encontrada"));
        return poliza.getRiesgos();
    }

    @Override
    @Transactional
    public void cancelarRiesgo(Long id) {
        RiesgoEntity riesgo = riesgoRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Riesgo no encontrado"));
        riesgo.setEstado("CANCELADO");
        riesgoRepository.save(riesgo);
    }

}
