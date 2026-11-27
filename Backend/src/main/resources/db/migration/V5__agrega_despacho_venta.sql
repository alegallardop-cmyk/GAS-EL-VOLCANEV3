ALTER TABLE venta ADD COLUMN direccion VARCHAR(200);
ALTER TABLE venta ADD COLUMN comuna VARCHAR(100);
ALTER TABLE venta ADD COLUMN horario VARCHAR(50);

UPDATE venta SET direccion = 'Calle Arauco 456', comuna = 'Chillán Viejo', horario = 'Mañana (9:00 a 13:00)' WHERE id = 1;
UPDATE venta SET direccion = 'Av. Libertad 123', comuna = 'Chillán', horario = 'Tarde (14:00 a 19:00)' WHERE id = 2;
