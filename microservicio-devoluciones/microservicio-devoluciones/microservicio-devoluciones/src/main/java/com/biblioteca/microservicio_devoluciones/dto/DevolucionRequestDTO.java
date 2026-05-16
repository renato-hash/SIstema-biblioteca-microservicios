package com.biblioteca.microservicio_devoluciones.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class DevolucionRequestDTO {
    @NotNull(message = "ID de prestamo obligatorio")
    private Long prestamoId;
    @NotBlank(message = "Estado del libro obligatorio")
    private String estadoLibro;
    private String observacion;

    public Long getPrestamoId() { return prestamoId; }
    public void setPrestamoId(Long prestamoId) { this.prestamoId = prestamoId; }
    public String getEstadoLibro() { return estadoLibro; }
    public void setEstadoLibro(String estadoLibro) { this.estadoLibro = estadoLibro; }
    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }
}