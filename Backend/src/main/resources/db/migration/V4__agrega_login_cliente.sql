ALTER TABLE cliente ADD COLUMN clave VARCHAR(255);
ALTER TABLE cliente ADD COLUMN rol VARCHAR(20) NOT NULL DEFAULT 'USER';

UPDATE cliente SET clave = '$2a$10$O805svWrSd1G9TFfA7Kj3em2KuKGx4rnfE0jGflpIAktYbS1/1gOO', rol = 'USER';

INSERT INTO cliente (nombre, apellido, correo, telefono, direccion, comuna, tipo_cliente, clave, rol) VALUES
    ('Administradora', 'El Volcán', 'admin@volcan.cl', '912345678', 'Av. Libertad 123', 'Chillán', 'Comercial',
     '$2a$10$0j.W2drbQTPX95eyD5lGKuIUEe3rqCe/Mj9BD5cd6ofBBDh6jJ.WS', 'ADMIN');
