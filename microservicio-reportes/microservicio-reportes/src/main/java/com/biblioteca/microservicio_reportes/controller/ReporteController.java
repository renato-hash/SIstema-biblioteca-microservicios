package com.biblioteca.microservicio_reportes.controller;

import com.biblioteca.microservicio_reportes.dto.ReporteRequest;
import com.biblioteca.microservicio_reportes.model.Reporte;
import com.biblioteca.microservicio_reportes.service.ReporteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reportes")
@RequiredArgsConstructor
@Tag(name = "Reportes")
public class ReporteController {
    private final ReporteService service;

    @PostMapping
    @Operation(summary = "Generar reporte")
    public ResponseEntity<Reporte> crear(@Valid @RequestBody ReporteRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.generar(request));
    }

    @GetMapping
    @Operation(summary = "Listar reportes")
    public ResponseEntity<List<Reporte>> listar() {
        return ResponseEntity.ok(service.listar());
    }
}