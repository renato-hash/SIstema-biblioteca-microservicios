package com.biblioteca.libros.service;

import com.biblioteca.libros.entity.Libro;
import java.util.List;

public interface ILibroService {
    List<Libro> listarTodos();
    Libro guardar(Libro libro);
    Libro buscarPorId(Long id);
    void eliminar(Long id);
}