-- Se ejecuta automáticamente SOLO la primera vez que se crea el contenedor
SET NAMES utf8mb4;
USE empresa;

CREATE TABLE DEPARTAMENTOS (
    id     INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(80) NOT NULL UNIQUE
) ENGINE=InnoDB;

CREATE TABLE EMPLEADOS (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    nombre          VARCHAR(100) NOT NULL,
    puesto          VARCHAR(50),
    salario         DECIMAL(10,2) NOT NULL DEFAULT 0,
    id_departamento INT,
    CONSTRAINT fk_empleado_departamento
        FOREIGN KEY (id_departamento) REFERENCES DEPARTAMENTOS(id)
) ENGINE=InnoDB;

INSERT INTO DEPARTAMENTOS (nombre) VALUES
    ('Desarrollo'), ('Recursos Humanos'), ('Comercial');

INSERT INTO EMPLEADOS (nombre, puesto, salario, id_departamento) VALUES
    ('Ana Pérez',   'Analista',       1850.00, 1),
    ('Luis Gómez',  'Comercial',      1600.00, 3),
    ('Marta Ruiz',  'Técnica RR.HH.', 1700.00, 2),
    ('Pablo Soto',  'Programador',    1750.00, 1);
