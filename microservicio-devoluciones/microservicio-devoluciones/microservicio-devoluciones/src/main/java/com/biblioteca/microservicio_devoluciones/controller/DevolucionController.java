package com.biblioteca.microservicio_devoluciones.controller;

import com.biblioteca.microservicio_devoluciones.dto.DevolucionRequestDTO;
import com.biblioteca.microservicio_devoluciones.service.DevolucionService;
import com.biblioteca.microservicio_devoluciones.client.PrestamoClient;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/devoluciones")
public class DevolucionController {
    @Autowired
    private DevolucionService service;
    @Autowired
    private PrestamoClient prestamoClient;

    @Operation(summary = "Registrar devolucion")
    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody DevolucionRequestDTO dto) {
        if (!prestamoClient.verificarPrestamo(dto.getPrestamoId())) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Prestamo no existe");
        }
        return new ResponseEntity<>(service.procesar(dto.getPrestamoId(), dto.getEstadoLibro(), dto.getObservacion()), HttpStatus.CREATED);
    }
}