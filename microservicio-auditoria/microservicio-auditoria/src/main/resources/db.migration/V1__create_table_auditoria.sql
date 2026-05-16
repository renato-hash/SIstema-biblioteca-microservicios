CREATE TABLE auditorias (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    accion VARCHAR(255) NOT NULL,
    modulo VARCHAR(255) NOT NULL,
    usuario_id BIGINT NOT NULL,
    detalles TEXT,
    fecha_evento DATETIME NOT NULL
);