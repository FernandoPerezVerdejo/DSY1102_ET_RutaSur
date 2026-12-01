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
    patente VARCHAR(6) UNIQUE NOT NULL,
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

INSERT INTO vehiculo (id_tipo, rut_conductor, patente, marca, modelo, anio, cantidad_puertas, tiene_remolque, tiene_equipaje, cilindros, cantidad_ejes, rubro, tag)
VALUES (1, 19845321, 'ABCD12', 'Toyota', 'Corolla', 2021, 4, FALSE, NULL, NULL, NULL, NULL, TRUE);

INSERT INTO vehiculo (id_tipo, rut_conductor, patente, marca, modelo, anio, cantidad_puertas, tiene_remolque, tiene_equipaje, cilindros, cantidad_ejes, rubro, tag)
VALUES (1, 19845321, 'FGHI34', 'Hyundai', 'Tucson', 2022, 5, TRUE, NULL, NULL, NULL, NULL, TRUE);

INSERT INTO vehiculo (id_tipo, rut_conductor, patente, marca, modelo, anio, cantidad_puertas, tiene_remolque, tiene_equipaje, cilindros, cantidad_ejes, rubro, tag)
VALUES (1, 20456789, 'JKLM56', 'Mazda', 'CX-5', 2023, 5, FALSE, NULL, NULL, NULL, NULL, FALSE);

INSERT INTO vehiculo (id_tipo, rut_conductor, patente, marca, modelo, anio, cantidad_puertas, tiene_remolque, tiene_equipaje, cilindros, cantidad_ejes, rubro, tag)
VALUES (2, 20456789, 'XYZ78', 'Yamaha', 'MT-03', 2022, NULL, NULL, TRUE, 321, NULL, NULL, TRUE);

INSERT INTO vehiculo (id_tipo, rut_conductor, patente, marca, modelo, anio, cantidad_puertas, tiene_remolque, tiene_equipaje, cilindros, cantidad_ejes, rubro, tag)
VALUES (2, 17321654, 'QWE90', 'Honda', 'CB500F', 2020, NULL, NULL, FALSE, 471, NULL, NULL, FALSE);

INSERT INTO vehiculo (id_tipo, rut_conductor, patente, marca, modelo, anio, cantidad_puertas, tiene_remolque, tiene_equipaje, cilindros, cantidad_ejes, rubro, tag)
VALUES (3, 15678912, 'RT1234', 'Volvo', 'FH16', 2019, NULL, NULL, NULL, NULL, 4, 'Minería', TRUE);

INSERT INTO vehiculo (id_tipo, rut_conductor, patente, marca, modelo, anio, cantidad_puertas, tiene_remolque, tiene_equipaje, cilindros, cantidad_ejes, rubro, tag)
VALUES (3, 15678912, 'YU5678', 'Scania', 'R450', 2021, NULL, NULL, NULL, NULL, 3, 'Transporte Carga', TRUE);