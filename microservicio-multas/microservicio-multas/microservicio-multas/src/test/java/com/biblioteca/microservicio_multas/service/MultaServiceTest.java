package com.biblioteca.microservicio_multas.service;

import com.biblioteca.microservicio_multas.model.Multa;
import com.biblioteca.microservicio_multas.repository.MultaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class MultaServiceTest {
    @Mock
    private MultaRepository repository;
    @Mock
    private KafkaTemplate<String, String> kafkaTemplate;
    @InjectMocks
    private MultaService service;

    @Test
    void testGuardarMulta() {
        Multa multa = new Multa();
        multa.setId(1L);
        when(repository.save(any(Multa.class))).thenReturn(multa);
        Multa resultado = service.guardar(new Multa());
        assertNotNull(resultado);
        verify(kafkaTemplate, times(1)).send(eq("notificaciones-topic"), anyString());
    }
}