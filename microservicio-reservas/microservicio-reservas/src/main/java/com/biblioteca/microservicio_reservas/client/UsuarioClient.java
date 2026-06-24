package com.biblioteca.microservicio_reservas.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "MICROSERVICIO-USUARIOS")
public interface UsuarioClient {

    @GetMapping("/api/usuarios/{id}")
    Object obtenerUsuario(@PathVariable Long id);

}