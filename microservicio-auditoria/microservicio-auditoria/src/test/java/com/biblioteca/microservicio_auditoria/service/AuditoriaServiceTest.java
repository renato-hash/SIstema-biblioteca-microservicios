package com.biblioteca.microservicio_auditoria.service;

import com.biblioteca.microservicio_auditoria.dto.AuditoriaRequest;
import com.biblioteca.microservicio_auditoria.model.Auditoria;
import com.biblioteca.microservicio_auditoria.repository.AuditoriaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuditoriaServiceTest {
    @Mock
    private AuditoriaRepository repository;
    @InjectMocks
    private AuditoriaService service;

    @Test
    public void testRegistrar() {
        AuditoriaRequest request = new AuditoriaRequest();
        request.setModulo("Libros");
        request.setAccion("Crear");
        request.setUsuarioId(1L);
        when(repository.save(any(Auditoria.class))).thenReturn(new Auditoria());
        service.registrar(request);
        verify(repository, times(1)).save(any(Auditoria.class));
    }
}