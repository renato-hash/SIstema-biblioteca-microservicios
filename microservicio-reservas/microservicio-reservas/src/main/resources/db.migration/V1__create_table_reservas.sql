CREATE TABLE reservas (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          libro_id BIGINT NOT NULL,
                          usuario_id BIGINT NOT NULL,
                          fecha_reserva DATETIME NOT NULL,
                          estado VARCHAR(50) NOT NULL
);