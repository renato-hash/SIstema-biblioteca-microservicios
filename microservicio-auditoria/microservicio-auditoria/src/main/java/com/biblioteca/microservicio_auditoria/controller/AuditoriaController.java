package com.biblioteca.microservicio_auditoria.controller;

import com.biblioteca.microservicio_auditoria.dto.AuditoriaRequest;
import com.biblioteca.microservicio_auditoria.model.Auditoria;
import com.biblioteca.microservicio_auditoria.service.AuditoriaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/auditoria")
@RequiredArgsConstructor
@Tag(name = "Auditoría")
public class AuditoriaController {
    private final AuditoriaService service;

    @PostMapping
    @Operation(summary = "Crear registro")
    public ResponseEntity<Auditoria> crear(@Valid @RequestBody AuditoriaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.registrar(request));
    }

    @GetMapping
    @Operation(summary = "Listar registros")
    public ResponseEntity<List<Auditoria>> listar() {
        return ResponseEntity.ok(service.listar());
    }
}