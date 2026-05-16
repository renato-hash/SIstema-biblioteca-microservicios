CREATE TABLE notificaciones (
                                id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                mensaje VARCHAR(500) NOT NULL,
                                destinatario VARCHAR(255) NOT NULL,
                                fecha_envio DATETIME NOT NULL,
                                leido BOOLEAN DEFAULT FALSE
);