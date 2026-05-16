package com.biblioteca.microservicio_devoluciones.repository;

import com.biblioteca.microservicio_devoluciones.model.Devolucion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DevolucionRepository extends JpaRepository<Devolucion, Long> {
}