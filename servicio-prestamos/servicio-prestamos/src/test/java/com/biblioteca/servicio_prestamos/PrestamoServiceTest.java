package com.biblioteca.servicio_prestamos;

import com.biblioteca.prestamos.client.LibroClient;
import com.biblioteca.prestamos.client.UsuarioClient;
import com.biblioteca.prestamos.dto.LibroDTO;
import com.biblioteca.prestamos.dto.PrestamoRequest;
import com.biblioteca.prestamos.dto.UsuarioDTO;
import com.biblioteca.prestamos.entity.Prestamo;
import com.biblioteca.prestamos.repository.PrestamoRepository;
import com.biblioteca.prestamos.service.PrestamoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PrestamoServiceTest {

    @Mock
    private PrestamoRepository prestamoRepository;

    @Mock
    private UsuarioClient usuarioClient;

    @Mock
    private LibroClient libroClient;

    @InjectMocks
    private PrestamoService prestamoService;

    private PrestamoRequest request;
    private UsuarioDTO usuarioDTO;
    private LibroDTO libroDTO;
    private Prestamo prestamoGuardado;

    @BeforeEach
    void setUp() {
        request = new PrestamoRequest();
        request.setUsuarioId(1L);
        request.setLibroId(1L);

        usuarioDTO = new UsuarioDTO();
        usuarioDTO.setId(1L);

        libroDTO = new LibroDTO();
        libroDTO.setId(1L);

        prestamoGuardado = new Prestamo();
        prestamoGuardado.setId(1L);
        prestamoGuardado.setUsuarioId(1L);
        prestamoGuardado.setLibroId(1L);
        prestamoGuardado.setEstado("ACTIVO");
    }

    @Test
    void registrarPrestamoTest() {

        PrestamoRequest request = new PrestamoRequest();
        request.setUsuarioId(1L);
        request.setLibroId(1L);

        when(usuarioClient.obtenerUsuarioPorId(1L))
                .thenReturn(new Object());

        when(libroClient.obtenerLibroPorId(1L))
                .thenReturn(5);

        Prestamo prestamoGuardado = new Prestamo();
        prestamoGuardado.setId(1L);

        when(prestamoRepository.save(any(Prestamo.class)))
                .thenReturn(prestamoGuardado);

        Prestamo resultado =
                prestamoService.registrarPrestamo(request);

        assertNotNull(resultado);

        verify(usuarioClient, times(1))
                .obtenerUsuarioPorId(1L);

        verify(libroClient, times(1))
                .obtenerLibroPorId(1L);
    }
}