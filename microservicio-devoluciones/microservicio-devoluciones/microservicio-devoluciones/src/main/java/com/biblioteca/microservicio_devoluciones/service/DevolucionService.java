package com.biblioteca.microservicio_devoluciones.service;

import com.biblioteca.microservicio_devoluciones.model.Devolucion;
import com.biblioteca.microservicio_devoluciones.repository.DevolucionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class DevolucionService {
    @Autowired
    private DevolucionRepository repository;
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public Devolucion procesar(Long pId, String estado, String obs) {
        Devolucion d = new Devolucion();
        d.setPrestamoId(pId);
        d.setEstadoLibro(estado);
        d.setObservacion(obs);
        d.setFechaDevolucionReal(LocalDateTime.now());
        Devolucion g = repository.save(d);
        kafkaTemplate.send("notificaciones-topic", "Libro devuelto: " + pId);
        return g;
    }
}