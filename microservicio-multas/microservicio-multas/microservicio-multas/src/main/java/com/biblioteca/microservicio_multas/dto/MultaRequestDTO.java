package com.biblioteca.microservicio_multas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class MultaRequestDTO {
    @NotNull(message = "El ID de usuario es obligatorio")
    private Long usuarioId;
    @NotBlank(message = "El motivo es obligatorio")
    private String motivo;
    @NotNull(message = "El monto es obligatorio")
    @Positive(message = "El monto debe ser positivo")
    private Double monto;

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
    public Double getMonto() { return monto; }
    public void setMonto(Double monto) { this.monto = monto; }
}