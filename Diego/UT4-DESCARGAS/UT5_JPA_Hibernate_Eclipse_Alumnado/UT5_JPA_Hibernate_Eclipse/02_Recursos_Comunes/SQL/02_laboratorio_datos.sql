-- Semillas de Biblioteca adaptadas a las tablas prefijadas. Ejecutar una vez.
WHENEVER SQLERROR EXIT SQL.SQLCODE ROLLBACK
INSERT INTO ut5_autor (id,nombre) VALUES (1,'Elena Márquez');
INSERT INTO ut5_autor (id,nombre) VALUES (2,'Tomás Vidal');
INSERT INTO ut5_autor (id,nombre) VALUES (3,'Lucía Ferrer');
INSERT INTO ut5_autor (id,nombre) VALUES (4,'Nicolás Prado');
INSERT INTO ut5_autor (id,nombre) VALUES (5,'Sara Montes');
INSERT INTO ut5_categoria (id,nombre) VALUES (1,'Narrativa');
INSERT INTO ut5_categoria (id,nombre) VALUES (2,'Tecnología');
INSERT INTO ut5_categoria (id,nombre) VALUES (3,'Historia');
INSERT INTO ut5_categoria (id,nombre) VALUES (4,'Ciencia');
INSERT INTO ut5_categoria (id,nombre) VALUES (5,'Viajes');
INSERT INTO ut5_libro (id,titulo,isbn,anio,precio,sinopsis,imagen,autor_id,categoria_id) VALUES (1,'La ciudad de cristal','9780000000011',2024,19.90,'Una arquitecta descubre que los planos de su ciudad cambian cada noche.','/assets/img/covers/ciudad-cristal.svg',1,1);
INSERT INTO ut5_libro (id,titulo,isbn,anio,precio,sinopsis,imagen,autor_id,categoria_id) VALUES (2,'Java en el servidor','9780000000028',2025,32.50,'Guía práctica de HTTP, Servlets, JDBC y arquitectura por capas.','/assets/img/covers/java-servidor.svg',2,2);
INSERT INTO ut5_libro (id,titulo,isbn,anio,precio,sinopsis,imagen,autor_id,categoria_id) VALUES (3,'Cartas desde 1898','9780000000035',2021,21.00,'Correspondencia ficticia que recorre un cambio de siglo.','/assets/img/covers/cartas-1898.svg',3,3);
INSERT INTO ut5_libro (id,titulo,isbn,anio,precio,sinopsis,imagen,autor_id,categoria_id) VALUES (4,'Órbitas cercanas','9780000000042',2023,24.75,'Ciencia cotidiana para comprender satélites, estaciones y planetas.','/assets/img/covers/orbitas.svg',4,4);
INSERT INTO ut5_libro (id,titulo,isbn,anio,precio,sinopsis,imagen,autor_id,categoria_id) VALUES (5,'Rutas del norte','9780000000059',2022,18.40,'Itinerarios lentos entre costa, bosque y pequeñas ciudades.','/assets/img/covers/rutas-norte.svg',5,5);
INSERT INTO ut5_libro (id,titulo,isbn,anio,precio,sinopsis,imagen,autor_id,categoria_id) VALUES (6,'El último faro','9780000000066',2020,17.95,'Una guardiana intenta mantener encendida la señal durante una tormenta.','/assets/img/covers/ultimo-faro.svg',1,1);
INSERT INTO ut5_libro (id,titulo,isbn,anio,precio,sinopsis,imagen,autor_id,categoria_id) VALUES (7,'Datos que cuentan','9780000000073',2025,29.95,'Cómo transformar registros en información comprensible y fiable.','/assets/img/covers/datos.svg',2,2);
INSERT INTO ut5_libro (id,titulo,isbn,anio,precio,sinopsis,imagen,autor_id,categoria_id) VALUES (8,'Laboratorio azul','9780000000080',2024,23.60,'Experimentos y preguntas para mirar el océano de otra manera.','/assets/img/covers/laboratorio.svg',4,4);
COMMIT;
