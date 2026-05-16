package com.biblioteca.prestamos.client;

import com.biblioteca.prestamos.dto.LibroDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "microservicio-libros")
public interface LibroClient {
    @GetMapping("/api/libros/{id}")
    LibroDTO obtenerLibroPorId(@PathVariable Long id);
}