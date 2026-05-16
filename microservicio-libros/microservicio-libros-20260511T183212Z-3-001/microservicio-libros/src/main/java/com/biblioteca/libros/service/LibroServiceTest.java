package com.biblioteca.libros.service;


import com.biblioteca.libros.client.UsuarioClient;
import com.biblioteca.libros.dto.UsuarioDTO;
import com.biblioteca.libros.entity.Libro;
import com.biblioteca.libros.repository.LibroRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static jdk.jfr.internal.jfc.model.Constraint.any;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LibroServiceTest {

    @Mock
    private LibroRepository libroRepository;

    @Mock
    private UsuarioClient usuarioClient;

    @InjectMocks
    private LibroServiceImpl libroService;

    private Libro libro;
    private UsuarioDTO usuarioDTO;

    @BeforeEach
    void setUp() {
        libro = new Libro();
        libro.setId(1L);
        libro.setTitulo("Test Libro");
        libro.setIsbn("12345");

        usuarioDTO = new UsuarioDTO();
        usuarioDTO.setId(1L);
        usuarioDTO.setNombre("Bibliotecario Test");
    }

    @Test
    void guardarLibroExitosamente() {
        when(usuarioClient.obtenerUsuarioPorId(1L)).thenReturn(usuarioDTO);
        when(libroRepository.save(any(Libro.class))).thenReturn(libro);

        Libro resultado = libroService.guardar(libro);

        assertNotNull(resultado);
        assertEquals("Test Libro", resultado.getTitulo());
        verify(usuarioClient, times(1)).obtenerUsuarioPorId(1L);
        verify(libroRepository, times(1)).save(any(Libro.class));
    }
}