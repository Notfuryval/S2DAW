WHENEVER SQLERROR EXIT SQL.SQLCODE ROLLBACK
INSERT INTO ut5_taller (id,nombre) VALUES (1,'Taller Centro');
INSERT INTO ut5_taller (id,nombre) VALUES (2,'Taller Norte');
INSERT INTO ut5_orden (id,descripcion,importe,taller_id)
VALUES (1,'Revisión de transmisión',35.50,1);
INSERT INTO ut5_orden (id,descripcion,importe,taller_id)
VALUES (2,'Sustitución de cubierta',22.00,2);
COMMIT;
