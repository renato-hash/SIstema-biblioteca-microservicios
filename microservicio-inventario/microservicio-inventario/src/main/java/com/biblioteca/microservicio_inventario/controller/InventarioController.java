package com.biblioteca.microservicio_inventario.controller;

import com.biblioteca.microservicio_inventario.service.InventarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventario")
@RequiredArgsConstructor
public class InventarioController {

    private final InventarioService service;

    @GetMapping("/libro/{id}")
    public ResponseEntity<Integer> consultar(
            @PathVariable Long id
    ) {

        Integer stock =
                service.obtenerStock(id);

        return ResponseEntity.ok(stock);
    }
}