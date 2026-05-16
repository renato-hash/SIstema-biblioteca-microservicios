package com.biblioteca.microservicio_inventario.dto;
public class InventarioDTO {
    private Long libroId;
    private Integer stockActual;
    public InventarioDTO(Long libroId, Integer stockActual) {
        this.libroId = libroId;
        this.stockActual = stockActual;
    }
    public Long getLibroId() { return libroId; }
    public Integer getStockActual() { return stockActual; }
}