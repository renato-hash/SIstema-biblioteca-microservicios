package com.biblioteca.microservicio_inventario.listener;
import com.biblioteca.microservicio_inventario.service.InventarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class InventarioListener {
    @Autowired private InventarioService service;

    @KafkaListener(topics = "prestamos-topic", groupId = "inventario-group")
    public void alPrestar(String mensaje) {
        Long id = Long.parseLong(mensaje.replaceAll("[^0-9]", ""));
        service.actualizarStock(id, -1);
    }

    @KafkaListener(topics = "devoluciones-topic", groupId = "inventario-group")
    public void alDevolver(String mensaje) {
        Long id = Long.parseLong(mensaje.replaceAll("[^0-9]", ""));
        service.actualizarStock(id, 1);
    }
}