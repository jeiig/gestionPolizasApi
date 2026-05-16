package com.segurosbolivar.gestion_polizas.client;


import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Component
@Slf4j
public class CoreClient {

    private final RestTemplate restTemplate = new RestTemplate();


    private final String CORE_URL = "http://localhost:8080/core-mock/evento";

    public void enviarEventoCore(Long polizaId, String tipoEvento) {
        try {

            Map<String, Object> request = new HashMap<>();
            request.put("evento", tipoEvento);
            request.put("polizaId", polizaId);

            log.info(">>> Intentando notificar al CORE: Poliza ID {}, Evento {}", polizaId, tipoEvento);

            restTemplate.postForEntity(CORE_URL, request, String.class);

            log.info(">>> Notificación exitosa al CORE.");

        } catch (Exception e) {
            log.error("### No se pudo conectar con el CORE legado. El sistema continuará funcionando. Detalle: {}", e.getMessage());
        }
    }

}
