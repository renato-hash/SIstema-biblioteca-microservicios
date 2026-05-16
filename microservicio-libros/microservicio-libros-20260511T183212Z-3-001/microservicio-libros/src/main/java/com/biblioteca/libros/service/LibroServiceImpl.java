package com.biblioteca.libros.service;

import com.biblioteca.libros.client.UsuarioClient;
import com.biblioteca.libros.dto.UsuarioDTO;
import com.biblioteca.libros.entity.Libro;
import com.biblioteca.libros.repository.LibroRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroServiceImpl implements ILibroService {

    private static final Logger log = LoggerFactory.getLogger(LibroServiceImpl.class);

    @Autowired
    private LibroRepository libroRepository;

    @Autowired
    private UsuarioClient usuarioClient;

    @Override
    public List<Libro> listarTodos() {
        log.info("Ejecutando consulta de todos los libros");
        return libroRepository.findAll();
    }

    @Override
    public Libro guardar(Libro libro) {
        log.info("Iniciando registro de libro: {}", libro.getTitulo());
        try {
            UsuarioDTO usuario = usuarioClient.obtenerUsuarioPorId(1L);
            if (usuario != null) {
                Libro guardado = libroRepository.save(libro);
                log.info("Operación exitosa. Libro ID: {}", guardado.getId());
                return guardado;
            }
        } catch (Exception e) {
            log.error("Fallo en registro: {}", e.getMessage());
            throw new RuntimeException("Error de comunicación entre microservicios");
        }
        return null;
    }

    @Override
    public Libro buscarPorId(Long id) {
        log.info("Buscando libro con ID: {}", id);
        return libroRepository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Long id) {
        log.info("Eliminando libro con ID: {}", id);
        libroRepository.deleteById(id);
    }
}