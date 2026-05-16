CREATE TABLE inventario (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    libro_id BIGINT NOT NULL UNIQUE,
    stock_actual INT NOT NULL DEFAULT 0,
    ubicacion_pasillo VARCHAR(50)
);
