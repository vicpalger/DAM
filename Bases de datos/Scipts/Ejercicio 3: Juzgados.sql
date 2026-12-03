CREATE TABLE PLEITO(
cod_pleito int(9) PRIMARY KEY ,
resultado enum('culpable','inocente','sobresrido')
);

Create table recurso(
cod_rec int(9) ,
fecha DATE ,
cod_pleito int(9),
CONSTRAINT PK_recurso PRIMARY KEY (cod_rec , cod_pleito),
CONSTRAINT FK_recurso FOREIGN KEY (cod_pleito) REFErences PLEITO(cod_pleito)
);

