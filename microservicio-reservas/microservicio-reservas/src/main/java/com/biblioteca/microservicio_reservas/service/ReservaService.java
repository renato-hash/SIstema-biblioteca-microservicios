package com.biblioteca.microservicio_reservas.service;

import com.biblioteca.microservicio_reservas.dto.ReservaRequest;
import com.biblioteca.microservicio_reservas.model.Reserva;
import com.biblioteca.microservicio_reservas.repository.ReservaRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservaService {
    private static final Logger log = LoggerFactory.getLogger(ReservaService.class);
    private final ReservaRepository repository;

    public Reserva crear(ReservaRequest request) {
        log.info("Creando reserva para usuario {} y libro {}", request.getUsuarioId(), request.getLibroId());
        Reserva r = new Reserva();
        r.setLibroId(request.getLibroId());
        r.setUsuarioId(request.getUsuarioId());
        r.setFechaReserva(LocalDateTime.now());
        r.setEstado("ACTIVA");
        return repository.save(r);
    }

    public List<Reserva> listar() {
        return repository.findAll();
    }
}