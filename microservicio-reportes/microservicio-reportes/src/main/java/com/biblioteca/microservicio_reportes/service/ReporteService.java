package com.biblioteca.microservicio_reportes.service;

import com.biblioteca.microservicio_reportes.dto.ReporteRequest;
import com.biblioteca.microservicio_reportes.model.Reporte;
import com.biblioteca.microservicio_reportes.repository.ReporteRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReporteService {
    private static final Logger log = LoggerFactory.getLogger(ReporteService.class);
    private final ReporteRepository repository;

    public Reporte generar(ReporteRequest request) {
        log.info("Generando nuevo reporte: {}", request.getTitulo());
        Reporte r = new Reporte();
        r.setTitulo(request.getTitulo());
        r.setContenido(request.getContenido());
        r.setTipo(request.getTipo());
        r.setFechaGeneracion(LocalDateTime.now());
        return repository.save(r);
    }

    public List<Reporte> listar() {
        return repository.findAll();
    }
}