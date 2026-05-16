package com.biblioteca.microservicio_auditoria.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AuditoriaRequest {
    @NotBlank(message = "La acción es obligatoria")
    private String accion;
    @NotBlank(message = "El módulo es obligatorio")
    private String modulo;
    @NotNull(message = "El ID de usuario es obligatorio")
    private Long usuarioId;
    private String detalles;
}