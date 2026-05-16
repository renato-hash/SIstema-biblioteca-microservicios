package com.biblioteca.microservicio_multas.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "microservicio-usuarios")
public interface UsuarioClient {
    @GetMapping("/api/usuarios/existe/{id}")
    Boolean verificarExistencia(@PathVariable("id") Long id);
}