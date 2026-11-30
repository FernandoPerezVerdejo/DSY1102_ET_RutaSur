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

CREATE TABLE vehiculo(
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_tipo INT NOT NULL,
    rut_conductor INT NOT NULL,
    patente VARCHAR(6) NOT NULL,
    marca VARCHAR(20) NOT NULL,
    modelo VARCHAR(20) NOT NULL,
    anio INT NOT NULL,
    cantidad_puertas INT NULL,
    tiene_remolque BOOLEAN NULL,
    tiene_equipaje BOOLEAN NULL,
    cilindros INT NULL,
    cantidad_ejes INT NULL,
    rubro VARCHAR(20) NULL,
    tag BOOLEAN NOT NULL
);

ALTER TABLE vehiculo ADD CONSTRAINT fk_vehiculo_conductor
    FOREIGN KEY (rut_conductor)
    REFERENCES conductor(rut);

INSERT INTO tipo_vehiculo VALUES (1,"Auto");
INSERT INTO tipo_vehiculo VALUES (2,"Moto");
INSERT INTO tipo_vehiculo VALUES (3,"Camión");

INSERT INTO conductor (rut, dv, nombre, apellido, telefono)
    VALUES (19845321, 'K', 'Camila', 'Rojas', 987654321);
INSERT INTO conductor (rut, dv, nombre, apellido, telefono)
    VALUES (20456789, '3', 'Matías', 'Soto', 912345678);
INSERT INTO conductor (rut, dv, nombre, apellido, telefono)
    VALUES (15678912, '5', 'Jorge', 'Muñoz', 955443322);
INSERT INTO conductor (rut, dv, nombre, apellido, telefono)
    VALUES (17321654, '8', 'Valentina', 'Pérez', 977889900);