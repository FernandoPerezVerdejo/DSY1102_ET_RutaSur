CREATE DATABASE IF NOT EXISTS rutasur;
USE rutasur;

DROP TABLE IF EXISTS vehiculo;
DROP TABLE IF EXISTS conductor;

CREATE TABLE conductor (
    rut INT PRIMARY KEY,
    dv VARCHAR(1) NOT NULL,
    nombre VARCHAR(20) NOT NULL,
    apellido VARCHAR(20) NOT NULL,
    telefono INT NOT NULL
);

CREATE TABLE tipo_vehiculo(
    id INT PRIMARY KEY,
    descripcion VARCHAR(20) NOT NULL
);

INSERT INTO tipo_vehiculo VALUES (1,"Auto");
INSERT INTO tipo_vehiculo VALUES (2,"Moto");
INSERT INTO tipo_vehiculo VALUES (3,"Camión");

INSERT INTO conductor (rut, dv, nombre, apellido, telefono)
    VALUES (19845321, 'K', 'Camila', 'Rojas', 987654321);
INSERT INTO conductor (rut, dv, nombre, apellido, telefono)
    VALUES (20456789, '3', 'Matías', 'Soto', 912345678)
INSERT INTO conductor (rut, dv, nombre, apellido, telefono)
    VALUES (15678912, '5', 'Jorge', 'Muñoz', 955443322);
INSERT INTO conductor (rut, dv, nombre, apellido, telefono)
    VALUES (17321654, '8', 'Valentina', 'Pérez', 977889900);