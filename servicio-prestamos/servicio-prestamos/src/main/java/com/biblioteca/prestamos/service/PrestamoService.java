package com.biblioteca.prestamos.service;

import com.biblioteca.prestamos.client.LibroClient;
import com.biblioteca.prestamos.client.UsuarioClient;
import com.biblioteca.prestamos.dto.PrestamoRequest;
import com.biblioteca.prestamos.entity.Prestamo;
import com.biblioteca.prestamos.repository.PrestamoRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class PrestamoService {

    private static final Logger log =
            LoggerFactory.getLogger(PrestamoService.class);

    private final PrestamoRepository prestamoRepository;
    private final UsuarioClient usuarioClient;
    private final LibroClient libroClient;

    public Prestamo registrarPrestamo(
            PrestamoRequest request
    ) {

        log.info(
                "Iniciando registro de prestamo para Usuario: {} y Libro: {}",
                request.getUsuarioId(),
                request.getLibroId()
        );

        // Validar usuario
        usuarioClient.obtenerUsuarioPorId(
                request.getUsuarioId()
        );

        // Validar libro y stock
        Integer stock = libroClient.obtenerLibroPorId(
                request.getLibroId()
        );

        if(stock == null || stock <= 0){
            throw new RuntimeException(
                    "Libro sin stock disponible"
            );
        }

        Prestamo prestamo = new Prestamo();

        prestamo.setUsuarioId(
                request.getUsuarioId()
        );

        prestamo.setLibroId(
                request.getLibroId()
        );

        prestamo.setFechaPrestamo(
                LocalDate.now()
        );

        prestamo.setEstado(
                "ACTIVO"
        );

        Prestamo guardado =
                prestamoRepository.save(prestamo);

        log.info(
                "Prestamo registrado exitosamente con ID: {}",
                guardado.getId()
        );

        return guardado;
    }
}