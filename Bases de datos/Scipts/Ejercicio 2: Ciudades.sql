CREATE TABLE PAIS (
    nombre_p VARCHAR(30) PRIMARY KEY,
    bandera VARCHAR(70),
    renta DECIMAL(12, 2)
);

CREATE TABLE CIUDAD (
    nombre_c VARCHAR(40) PRIMARY KEY,
    habitantes INT,
    nombre_p VARCHAR(30),
    CONSTRAINT fk_ciudad_pais FOREIGN KEY (nombre_p) REFERENCES PAIS(nombre_p)
);