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
