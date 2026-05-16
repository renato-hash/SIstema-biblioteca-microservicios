CREATE TABLE prestamos (
        id BIGINT AUTO_INCREMENT PRIMARY KEY,
        usuario_id BIGINT NOT NULL,
        libro_id BIGINT NOT NULL,
        fecha_prestamo DATE NOT NULL,
        fecha_devolucion DATE,
        estado VARCHAR(20) NOT NULL
);