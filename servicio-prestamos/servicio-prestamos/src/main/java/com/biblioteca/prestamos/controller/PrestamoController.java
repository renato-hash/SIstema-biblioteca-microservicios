package com.biblioteca.prestamos.controller;

import com.biblioteca.prestamos.dto.PrestamoRequest;
import com.biblioteca.prestamos.entity.Prestamo;
import com.biblioteca.prestamos.service.PrestamoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prestamos")
@RequiredArgsConstructor
@Tag(name = "Gestion de Prestamos", description = "Endpoints para el ciclo de vida de prestamos")
public class PrestamoController {

    private final PrestamoService prestamoService;

    @PostMapping
    @Operation(summary = "Registrar un nuevo prestamo", description = "Valida existencia de usuario y libro antes de persistir")
    public ResponseEntity<Prestamo> crear(@Valid @RequestBody PrestamoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(prestamoService.registrarPrestamo(request));
    }
}