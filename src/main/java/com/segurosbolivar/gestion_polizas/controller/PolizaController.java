package com.segurosbolivar.gestion_polizas.controller;


import com.segurosbolivar.gestion_polizas.entity.PolizaEntity;
import com.segurosbolivar.gestion_polizas.entity.RiesgoEntity;
import com.segurosbolivar.gestion_polizas.model.EstadoPoliza;
import com.segurosbolivar.gestion_polizas.model.TipoPoliza;
import com.segurosbolivar.gestion_polizas.service.IPolizaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/polizas")
@RequiredArgsConstructor
@Slf4j
public class PolizaController {

    private final IPolizaService polizaService;


    @GetMapping
    public ResponseEntity<List<PolizaEntity>> listar(
            @RequestParam(required = false) TipoPoliza tipo,
            @RequestParam(required = false) EstadoPoliza estado) {
        return ResponseEntity.ok(polizaService.listarConFiltros(tipo, estado));
    }


    @GetMapping("/{id}/riesgos")
    public ResponseEntity<List<RiesgoEntity>> obtenerRiesgos(@PathVariable Long id) {
        return ResponseEntity.ok(polizaService.obtenerRiesgosPorPoliza(id));
    }


    @PostMapping("/{id}/renovar")
    public ResponseEntity<PolizaEntity> renovar(@PathVariable Long id) {
        return ResponseEntity.ok(polizaService.renovarPoliza(id));
    }


    @PostMapping("/{id}/cancelar")
    public ResponseEntity<Void> cancelar(@PathVariable Long id) {
        polizaService.cancelarPoliza(id);
        return ResponseEntity.noContent().build();
    }


    @PostMapping("/{id}/riesgos")
    public ResponseEntity<Void> agregarRiesgo(@PathVariable Long id, @RequestBody RiesgoEntity riesgo) {
        polizaService.agregarRiesgo(id, riesgo);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


    @PostMapping("/core-mock/evento")
    public ResponseEntity<Void> mockCore(@RequestBody Map<String, Object> payload) {
        log.info("[MOCK CORE] Registro de log obligatorio: Se recibió evento {} para polizaId {}",
                payload.get("evento"), payload.get("polizaId"));
        return ResponseEntity.ok().build();
    }
}
