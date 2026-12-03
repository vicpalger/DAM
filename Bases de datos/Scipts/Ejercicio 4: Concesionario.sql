CREATE TABLE Empleado(
cod_emp int PRIMARY KEY ,
telf char(9) 
);
CREATE Table Cliente(
dni char(9) PRIMARY KEY ,
nombre varchar(30),
apellido varchar (60)
);
CREATE TABLE Coche (
n_bastidor char(17) PRIMARY KEY ,
marca varchar(20),
modelo varchar(15),
color enum ('rojo','blanco','azul','negro','plata','gris','amarillo','verde'),
matricula char(9) UNIQUE 
);
CREATE TABLE venta(
dni char(9),
n_bastidor char(17) UNIQUE ,
cod_emp int,
fecha date,
precio int,
CONSTRAINT pk PRIMARY KEY (dni ,n_bastidor),
CONSTRAINT fk_cliente FOREIGN KEy (dni) REFERENCES Cliente(dni),
CONSTRAINT fk_coche FOREIGN KEY (n_bastidor) REFERENCES Coche(n_bastidor),
CONSTRAINT fk_empleado FOREIGN KEY (cod_emp) REFERENCES Empleado(cod_emp),
CONSTRAINT ch_precio CHECK (precio > 0)
);
