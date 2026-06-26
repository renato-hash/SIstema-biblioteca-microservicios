package com.biblioteca.microservicio_notificaciones.service;

import com.biblioteca.microservicio_notificaciones.dto.NotificacionRequest;
import com.biblioteca.microservicio_notificaciones.model.Notificacion;
import com.biblioteca.microservicio_notificaciones.repository.NotificacionRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificacionService {

    private static final Logger log = LoggerFactory.getLogger(NotificacionService.class);

    private final NotificacionRepository repository;

    public Notificacion enviar(NotificacionRequest request) {
        log.info("Enviando notificación a: {}", request.getDestinatario());

        Notificacion n = new Notificacion();
        n.setMensaje(request.getMensaje());
        n.setDestinatario(request.getDestinatario());
        n.setFechaEnvio(LocalDateTime.now());
        n.setLeido(false);

        return repository.save(n);
    }

    public Notificacion registrarNotificacion(String mensaje, String destinatario) {

        Notificacion n = new Notificacion();
        n.setMensaje(mensaje);
        n.setDestinatario(destinatario);
        n.setFechaEnvio(LocalDateTime.now());
        n.setLeido(false);

        return repository.save(n);
    }

    public List<Notificacion> listarTodas() {
        return repository.findAll();
    }
}