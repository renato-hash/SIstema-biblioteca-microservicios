package com.biblioteca.microservicio_reservas.controller;

import com.biblioteca.microservicio_reservas.dto.ReservaRequest;
import com.biblioteca.microservicio_reservas.model.Reserva;
import com.biblioteca.microservicio_reservas.service.ReservaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reservas")
@RequiredArgsConstructor
@Tag(name = "Reservas")
public class ReservaController {

    private final ReservaService service;

    @PostMapping
    @Operation(summary = "Crear reserva")
    public ResponseEntity<Reserva> crear(
            @Valid @RequestBody ReservaRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.crear(request));
    }

    @GetMapping
    @Operation(summary = "Listar reservas")
    public ResponseEntity<List<Reserva>> listar() {

        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener reserva por ID")
    public ResponseEntity<Reserva> obtenerPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar reserva")
    public ResponseEntity<Void> eliminar(
            @PathVariable Long id) {

        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}