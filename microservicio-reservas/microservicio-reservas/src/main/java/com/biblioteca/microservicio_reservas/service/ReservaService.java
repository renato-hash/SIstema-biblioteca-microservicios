package com.biblioteca.microservicio_reservas.service;

import com.biblioteca.microservicio_reservas.dto.ReservaRequest;
import com.biblioteca.microservicio_reservas.model.Reserva;
import com.biblioteca.microservicio_reservas.repository.ReservaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservaService {

    private final ReservaRepository repository;

    public Reserva crear(ReservaRequest request) {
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

    public Reserva obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}