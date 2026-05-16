package com.biblioteca.libros.controller;

import com.biblioteca.libros.entity.Libro;
import com.biblioteca.libros.service.ILibroService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libros")
@Tag(name = "Microservicio de Libros", description = "Endpoints para la gestión de biblioteca")
public class LibroController {

    @Autowired
    private ILibroService libroService; // <--- ESTO ES VITAL PARA QUE NO DÉ ERROR

    @Operation(summary = "Listar libros", description = "Obtiene todos los registros de la base de datos db_libros")
    @GetMapping
    public ResponseEntity<List<Libro>> listar() {
        return ResponseEntity.ok(libroService.listarTodos());
    }

    @Operation(summary = "Crear libro", description = "Registra un nuevo libro validando que el usuario exista")
    @PostMapping
    public ResponseEntity<Libro> crear(@Valid @RequestBody Libro libro) {
        return new ResponseEntity<>(libroService.guardar(libro), HttpStatus.CREATED);
    }
}