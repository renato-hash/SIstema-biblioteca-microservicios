package com.biblioteca.microservicio_devoluciones.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "microservicio-prestamos")
public interface PrestamoClient {
    @GetMapping("/api/prestamos/existe/{id}")
    Boolean verificarPrestamo(@PathVariable Long id);
}