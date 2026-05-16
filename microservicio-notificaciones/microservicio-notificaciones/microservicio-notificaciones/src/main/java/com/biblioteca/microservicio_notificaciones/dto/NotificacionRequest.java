package com.biblioteca.microservicio_notificaciones.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class NotificacionRequest {
    @NotBlank(message = "El destinatario es requerido")
    private String destinatario;
    @NotBlank(message = "El mensaje no puede estar vacío")
    private String mensaje;
}