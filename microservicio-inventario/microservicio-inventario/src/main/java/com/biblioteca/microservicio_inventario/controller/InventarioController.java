package com.biblioteca.microservicio_inventario.controller;
import com.biblioteca.microservicio_inventario.service.InventarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventario")
public class InventarioController {
    @Autowired private InventarioService service;

    @GetMapping("/libro/{id}")
    public ResponseEntity<Integer> consultar(@PathVariable Long id) {
        Integer stock = service.obtenerStock(id);
        return ResponseEntity.ok(stock);
    }
}