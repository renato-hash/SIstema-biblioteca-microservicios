package com.biblioteca.microservicio_auditoria.service;

import com.biblioteca.microservicio_auditoria.dto.AuditoriaRequest;
import com.biblioteca.microservicio_auditoria.model.Auditoria;
import com.biblioteca.microservicio_auditoria.repository.AuditoriaRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuditoriaService {
    private static final Logger log = LoggerFactory.getLogger(AuditoriaService.class);
    private final AuditoriaRepository repository;

    public Auditoria registrar(AuditoriaRequest request) {
        log.info("Auditoría: {} en {}", request.getAccion(), request.getModulo());
        Auditoria a = new Auditoria();
        a.setAccion(request.getAccion());
        a.setModulo(request.getModulo());
        a.setUsuarioId(request.getUsuarioId());
        a.setDetalles(request.getDetalles());
        a.setFechaEvento(LocalDateTime.now());
        return repository.save(a);
    }

    public List<Auditoria> listar() {
        return repository.findAll();
    }
}