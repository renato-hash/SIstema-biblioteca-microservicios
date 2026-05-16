CREATE TABLE devoluciones (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    prestamo_id BIGINT NOT NULL,
    fecha_devolucion_real DATETIME NOT NULL,
    estado_libro VARCHAR(50) NOT NULL,
    observaciones VARCHAR(255)
);