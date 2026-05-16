package com.biblioteca.microservicio_auditoria.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "auditorias")
@Data
public class Auditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String accion;
    private String modulo;
    private Long usuarioId;
    private String detalles;
    private LocalDateTime fechaEvento;
}