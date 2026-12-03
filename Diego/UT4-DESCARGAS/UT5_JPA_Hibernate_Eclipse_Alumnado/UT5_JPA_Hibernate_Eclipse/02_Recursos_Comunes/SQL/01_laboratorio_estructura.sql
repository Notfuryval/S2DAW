-- F5 en SQL Developer. Crear una vez por usuario de laboratorio.
WHENEVER SQLERROR EXIT SQL.SQLCODE ROLLBACK
CREATE TABLE ut5_autor (
  id NUMBER(19),
  nombre VARCHAR2(120) NOT NULL,
  CONSTRAINT pk_ut5_autor PRIMARY KEY (id),
  CONSTRAINT uk_ut5_autor_nombre UNIQUE (nombre)
);

CREATE TABLE ut5_categoria (
  id NUMBER(19),
  nombre VARCHAR2(80) NOT NULL,
  CONSTRAINT pk_ut5_categoria PRIMARY KEY (id),
  CONSTRAINT uk_ut5_categoria_nombre UNIQUE (nombre)
);

CREATE TABLE ut5_libro (
  id NUMBER(19),
  titulo VARCHAR2(180) NOT NULL,
  isbn VARCHAR2(20) NOT NULL,
  anio NUMBER(4) NOT NULL,
  precio NUMBER(10,2) DEFAULT 0 NOT NULL,
  sinopsis VARCHAR2(1200),
  imagen VARCHAR2(300),
  autor_id NUMBER NOT NULL,
  categoria_id NUMBER NOT NULL,
  CONSTRAINT pk_ut5_libro PRIMARY KEY (id),
  CONSTRAINT uk_ut5_libro_isbn UNIQUE (isbn),
  CONSTRAINT ck_ut5_libro_anio CHECK (anio BETWEEN 1450 AND 2100),
  CONSTRAINT ck_ut5_libro_precio CHECK (precio >= 0),
  CONSTRAINT fk_ut5_libro_autor FOREIGN KEY (autor_id) REFERENCES ut5_autor(id),
  CONSTRAINT fk_ut5_libro_categoria FOREIGN KEY (categoria_id) REFERENCES ut5_categoria(id)
);

CREATE SEQUENCE ut5_autor_seq START WITH 100 INCREMENT BY 1 NOCACHE;
CREATE SEQUENCE ut5_categoria_seq START WITH 100 INCREMENT BY 1 NOCACHE;
CREATE SEQUENCE ut5_libro_seq START WITH 100 INCREMENT BY 1 NOCACHE;
CREATE SEQUENCE ut5_titulo_demo_seq START WITH 100 INCREMENT BY 1 NOCACHE;
CREATE SEQUENCE ut5_ejemplar_seq START WITH 100 INCREMENT BY 1 NOCACHE;

CREATE TABLE ut5_titulo_demo (
    id NUMBER(19) PRIMARY KEY,
    nombre VARCHAR2(120) NOT NULL
);
CREATE TABLE ut5_ejemplar (
    id NUMBER(19) PRIMARY KEY,
    codigo VARCHAR2(60) NOT NULL,
    titulo_id NUMBER(19) NOT NULL,
    CONSTRAINT fk_ut5_ejemplar_titulo FOREIGN KEY (titulo_id) REFERENCES ut5_titulo_demo(id)
);
