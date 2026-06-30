package com.biblioteca.prestamos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="MICROSERVICIO-INVENTARIO")
public interface LibroClient {

    @GetMapping("/api/inventario/libro/{id}")
    Integer obtenerLibroPorId(
            @PathVariable Long id
    );
}