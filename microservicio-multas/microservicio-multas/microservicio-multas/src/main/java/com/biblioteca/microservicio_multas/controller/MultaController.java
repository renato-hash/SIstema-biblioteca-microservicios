package com.biblioteca.microservicio_multas.controller;

import com.biblioteca.microservicio_multas.dto.MultaRequestDTO;
import com.biblioteca.microservicio_multas.model.Multa;
import com.biblioteca.microservicio_multas.service.MultaService;
import com.biblioteca.microservicio_multas.client.UsuarioClient;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/multas")
public class MultaController {
    @Autowired
    private MultaService service;
    @Autowired
    private UsuarioClient usuarioClient;

    @Operation(summary = "Crear nueva multa con validacion Feign")
    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody MultaRequestDTO dto) {
        if (!usuarioClient.verificarExistencia(dto.getUsuarioId())) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Usuario inexistente");
        }
        Multa multa = new Multa();
        multa.setUsuarioId(dto.getUsuarioId());
        multa.setMotivo(dto.getMotivo());
        multa.setMonto(dto.getMonto());
        multa.setFechaEmision(LocalDateTime.now());
        multa.setEstado("PENDIENTE");
        return new ResponseEntity<>(service.guardar(multa), HttpStatus.CREATED);
    }

    @GetMapping("/usuario/{id}")
    public ResponseEntity<List<Multa>> listarPorUsuario(@PathVariable Long id) {
        return ResponseEntity.ok(service.listarPorUsuario(id));
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Multa>> listarPorEstado(@PathVariable String estado) {
        return ResponseEntity.ok(service.listarPorEstado(estado));
    }
}