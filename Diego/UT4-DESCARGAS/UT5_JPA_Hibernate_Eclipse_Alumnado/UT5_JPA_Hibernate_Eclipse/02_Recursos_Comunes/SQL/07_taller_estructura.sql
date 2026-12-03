WHENEVER SQLERROR EXIT SQL.SQLCODE ROLLBACK
CREATE TABLE ut5_taller (
    id NUMBER(19) PRIMARY KEY,
    nombre VARCHAR2(80) NOT NULL
);
CREATE TABLE ut5_orden (
    id NUMBER(19) PRIMARY KEY,
    descripcion VARCHAR2(120) NOT NULL,
    importe NUMBER(8,2) NOT NULL,
    taller_id NUMBER(19) NOT NULL,
    CONSTRAINT ck_ut5_orden_importe CHECK (importe >= 0),
    CONSTRAINT fk_ut5_orden_taller FOREIGN KEY (taller_id) REFERENCES ut5_taller(id)
);
CREATE SEQUENCE ut5_orden_seq START WITH 100 INCREMENT BY 1 NOCACHE;
