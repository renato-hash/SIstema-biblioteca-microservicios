package com.biblioteca.microservicio_auditoria.consumer;

import com.biblioteca.microservicio_auditoria.dto.AuditoriaRequest;
import com.biblioteca.microservicio_auditoria.service.AuditoriaService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class AuditoriaConsumer {
    private final AuditoriaService service;

    @KafkaListener(topics = "auditoria-topic", groupId = "grupo-auditoria")
    public void escucharEventos(AuditoriaRequest request) {
        service.registrar(request);
    }
}