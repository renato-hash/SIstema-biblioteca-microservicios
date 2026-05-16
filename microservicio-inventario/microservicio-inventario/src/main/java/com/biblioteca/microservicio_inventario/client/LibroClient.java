package com.biblioteca.microservicio_inventario.client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "microservicio-libros")
public interface LibroClient {
    @GetMapping("/api/libros/existe/{id}")
    Boolean verificarLibro(@PathVariable Long id);
}