ALTER TABLE producto ADD COLUMN uso VARCHAR(255);

UPDATE producto SET uso = 'Cocinas pequeñas y calefont de bajo consumo.' WHERE kilos = 5;
UPDATE producto SET uso = 'Cocinas de 3 a 4 platos, calefont y estufas.' WHERE kilos = 11;
UPDATE producto SET uso = 'Casas grandes, locales comerciales y uso intensivo.' WHERE kilos = 15;
