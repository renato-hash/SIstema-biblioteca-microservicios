package com.biblioteca.microservicio_notificaciones.controller;

import com.biblioteca.microservicio_notificaciones.dto.NotificacionRequest;
import com.biblioteca.microservicio_notificaciones.model.Notificacion;
import com.biblioteca.microservicio_notificaciones.service.NotificacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notificaciones")
@RequiredArgsConstructor
public class NotificacionController {

    private final NotificacionService service;

    @PostMapping
    public ResponseEntity<Notificacion> enviar(@Valid @RequestBody NotificacionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.enviar(request));
    }
}