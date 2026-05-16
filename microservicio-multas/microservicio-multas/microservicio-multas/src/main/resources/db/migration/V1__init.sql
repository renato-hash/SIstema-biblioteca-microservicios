CREATE TABLE multas (
        id BIGINT AUTO_INCREMENT PRIMARY KEY,
        usuario_id BIGINT NOT NULL,
        motivo VARCHAR(200) NOT NULL,
        monto DOUBLE NOT NULL,
        fecha_emision DATETIME NOT NULL,
        estado VARCHAR(20) NOT NULL
);