package com.biblioteca.microservicio_reservas;

import com.biblioteca.microservicio_reservas.client.UsuarioClient;
import com.biblioteca.microservicio_reservas.dto.ReservaRequest;
import com.biblioteca.microservicio_reservas.model.Reserva;
import com.biblioteca.microservicio_reservas.repository.ReservaRepository;
import com.biblioteca.microservicio_reservas.service.ReservaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ReservaServiceTest {

    @Mock
    private ReservaRepository repository;

    @Mock
    private UsuarioClient usuarioClient;

    @InjectMocks
    private ReservaService service;

    private ReservaRequest request;

    @BeforeEach
    void setUp() {
        request = new ReservaRequest();
        request.setUsuarioId(1L);
        request.setLibroId(10L);
        request.setFechaReserva(LocalDate.now());
        request.setEstado("ACTIVA");
    }

    @Test
    void crearReservaExitosamente() {
        when(usuarioClient.obtenerUsuario(anyLong())).thenReturn(new Object());
        when(repository.save(any(Reserva.class))).thenAnswer(i -> i.getArgument(0));

        Reserva resultado = service.crearReserva(request);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getUsuarioId());
        verify(usuarioClient, times(1)).obtenerUsuario(1L);
        verify(repository, times(1)).save(any(Reserva.class));
    }
}