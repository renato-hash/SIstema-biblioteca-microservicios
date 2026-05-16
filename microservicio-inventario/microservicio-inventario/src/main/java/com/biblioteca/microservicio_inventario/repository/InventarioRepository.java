package com.biblioteca.microservicio_inventario.repository;
import com.biblioteca.microservicio_inventario.model.Inventario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface InventarioRepository extends JpaRepository<Inventario, Long> {
    Optional<Inventario> findByLibroId(Long libroId);
}