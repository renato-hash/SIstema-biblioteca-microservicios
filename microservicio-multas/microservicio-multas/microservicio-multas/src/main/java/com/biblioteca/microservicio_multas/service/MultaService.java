package com.biblioteca.microservicio_multas.service;

import com.biblioteca.microservicio_multas.model.Multa;
import com.biblioteca.microservicio_multas.repository.MultaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MultaService {
    @Autowired
    private MultaRepository repository;
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public Multa guardar(Multa multa) {
        Multa guardada = repository.save(multa);
        kafkaTemplate.send("notificaciones-topic", "Multa generada ID: " + guardada.getId());
        return guardada;
    }

    public List<Multa> listarPorUsuario(Long id) {
        return repository.findByUsuarioId(id);
    }

    public List<Multa> listarPorEstado(String estado) {
        return repository.findByEstado(estado);
    }
}