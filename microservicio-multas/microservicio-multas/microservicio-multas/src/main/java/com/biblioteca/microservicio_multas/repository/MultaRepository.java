package com.biblioteca.microservicio_multas.repository;

import com.biblioteca.microservicio_multas.model.Multa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface MultaRepository extends JpaRepository<Multa, Long> {
    List<Multa> findByUsuarioId(Long usuarioId);
    List<Multa> findByEstado(String estado);
    @Query("SELECT m FROM Multa m WHERE m.monto > :minimo")
    List<Multa> buscarMultasAltas(@Param("minimo") Double minimo);
}