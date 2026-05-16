package com.biblioteca.microservicio_reportes.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ReporteRequest {
    @NotBlank(message = "El título es obligatorio")
    private String titulo;
    @NotBlank(message = "El contenido no puede estar vacío")
    private String contenido;
    @NotBlank(message = "El tipo es obligatorio")
    private String tipo;
}
