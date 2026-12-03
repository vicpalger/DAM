CREATE TABLE PELICULAS (
    cod_pel INT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    director VARCHAR(50),
    anyo DATE,
    genero ENUM ('suspense', 'accion', 'terror', 'comedia', 'drama', 'cienciafic'),
    visionada ENUM ('si', 'no'),
    CONSTRAINT ch_cod_pel CHECK (cod_pel > 0)
);