package com.biblioteca.microservicio_notificaciones.listener;

import com.biblioteca.microservicio_notificaciones.service.NotificacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class NotificacionListener {
    @Autowired
    private NotificacionService service;

    @KafkaListener(topics = "notificaciones-topic", groupId = "notificaciones-group")
    public void recibirEvento(String mensaje) {
        service.registrarNotificacion(mensaje, "SISTEMA");
    }
}