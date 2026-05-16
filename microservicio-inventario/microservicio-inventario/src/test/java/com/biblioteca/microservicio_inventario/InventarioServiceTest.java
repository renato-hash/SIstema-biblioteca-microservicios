package com.biblioteca.microservicio_inventario;
import com.biblioteca.microservicio_inventario.repository.InventarioRepository;
import com.biblioteca.microservicio_inventario.service.InventarioService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class InventarioServiceTest {
    @Mock private InventarioRepository repository;
    @InjectMocks private InventarioService service;

    @Test
    void testActualizarStock() {
        service.actualizarStock(1L, 1);
        verify(repository, times(1)).findByLibroId(1L);
    }
}