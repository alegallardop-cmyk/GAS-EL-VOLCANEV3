CREATE DATABASE IF NOT EXISTS gas_el_volcan CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE gas_el_volcan;

CREATE TABLE producto (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(255),
    kilos INT NOT NULL,
    precio INT NOT NULL,
    categoria VARCHAR(50)
);

CREATE TABLE cliente (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    correo VARCHAR(150) NOT NULL,
    telefono VARCHAR(20),
    direccion VARCHAR(200),
    comuna VARCHAR(100),
    tipo_cliente VARCHAR(50)
);

CREATE TABLE venta (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    fecha DATE NOT NULL,
    cliente_id BIGINT NOT NULL,
    producto_id BIGINT NOT NULL,
    cantidad INT NOT NULL,
    total INT NOT NULL,
    medio_pago VARCHAR(50)
);

INSERT INTO producto (nombre, descripcion, kilos, precio, categoria) VALUES
    ('Cilindro de gas 5 kg', 'Ideal para cocinas pequeñas o calefont.', 5, 9990, 'Residencial'),
    ('Cilindro de gas 11 kg', 'El más pedido por las familias.', 11, 16990, 'Residencial'),
    ('Cilindro de gas 15 kg', 'Para casas grandes o locales comerciales.', 15, 21990, 'Comercial');

INSERT INTO cliente (nombre, apellido, correo, telefono, direccion, comuna, tipo_cliente) VALUES
    ('Juan', 'Pérez', 'juan.perez@gmail.com', '987654321', 'Calle Arauco 456', 'Chillán Viejo', 'Residencial'),
    ('María', 'González', 'maria.gonzalez@gmail.com', '912345678', 'Av. Libertad 123', 'Chillán', 'Comercial');

INSERT INTO venta (fecha, cliente_id, producto_id, cantidad, total, medio_pago) VALUES
    ('2026-11-10', 1, 2, 2, 33980, 'Efectivo al recibir'),
    ('2026-11-11', 2, 3, 1, 21990, 'Transferencia');

ALTER TABLE producto ADD COLUMN uso VARCHAR(255);

UPDATE producto SET uso = 'Cocinas pequeñas y calefont de bajo consumo.' WHERE kilos = 5;
UPDATE producto SET uso = 'Cocinas de 3 a 4 platos, calefont y estufas.' WHERE kilos = 11;
UPDATE producto SET uso = 'Casas grandes, locales comerciales y uso intensivo.' WHERE kilos = 15;

ALTER TABLE cliente ADD COLUMN clave VARCHAR(255);
ALTER TABLE cliente ADD COLUMN rol VARCHAR(20) NOT NULL DEFAULT 'USER';

UPDATE cliente SET clave = '$2a$10$O805svWrSd1G9TFfA7Kj3em2KuKGx4rnfE0jGflpIAktYbS1/1gOO', rol = 'USER';

INSERT INTO cliente (nombre, apellido, correo, telefono, direccion, comuna, tipo_cliente, clave, rol) VALUES
    ('Administradora', 'El Volcán', 'admin@volcan.cl', '912345678', 'Av. Libertad 123', 'Chillán', 'Comercial',
     '$2a$10$0j.W2drbQTPX95eyD5lGKuIUEe3rqCe/Mj9BD5cd6ofBBDh6jJ.WS', 'ADMIN');

ALTER TABLE venta ADD COLUMN direccion VARCHAR(200);
ALTER TABLE venta ADD COLUMN comuna VARCHAR(100);
ALTER TABLE venta ADD COLUMN horario VARCHAR(50);

UPDATE venta SET direccion = 'Calle Arauco 456', comuna = 'Chillán Viejo', horario = 'Mañana (9:00 a 13:00)' WHERE id = 1;
UPDATE venta SET direccion = 'Av. Libertad 123', comuna = 'Chillán', horario = 'Tarde (14:00 a 19:00)' WHERE id = 2;

