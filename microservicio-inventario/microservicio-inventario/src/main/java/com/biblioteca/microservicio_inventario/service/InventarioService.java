package com.biblioteca.microservicio_inventario.service;

import com.biblioteca.microservicio_inventario.model.Inventario;
import com.biblioteca.microservicio_inventario.repository.InventarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InventarioService {

    @Autowired
    private InventarioRepository repository;

    public void actualizarStock(Long libroId, int cantidad) {
        Inventario inv = repository.findByLibroId(libroId)
                .orElseGet(() -> {
                    Inventario nuevo = new Inventario();
                    nuevo.setLibroId(libroId);
                    nuevo.setStockActual(0);
                    return nuevo;
                });

        inv.setStockActual(inv.getStockActual() + cantidad);

        repository.save(inv);
    }

    public Integer obtenerStock(Long libroId) {
        return repository.findByLibroId(libroId)
                .map(Inventario::getStockActual)
                .orElse(0);
    }
}