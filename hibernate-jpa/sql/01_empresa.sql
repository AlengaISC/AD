-- ============================================================
--  Base de datos "empresa" para los ejemplos de la UD3
--  Se ejecuta automáticamente la PRIMERA vez que arranca MySQL
-- ============================================================
SET
    NAMES utf8mb4;

USE empresa;

CREATE TABLE
    departamentos (
        id INT AUTO_INCREMENT PRIMARY KEY,
        nombre VARCHAR(50) NOT NULL UNIQUE,
        localidad VARCHAR(50)
    );

CREATE TABLE
    empleados (
        id INT AUTO_INCREMENT PRIMARY KEY,
        nombre VARCHAR(100) NOT NULL,
        puesto VARCHAR(50),
        salario DECIMAL(10, 2) NOT NULL,
        fecha_alta DATE,
        id_departamento INT,
        CONSTRAINT fk_empleado_departamento FOREIGN KEY (id_departamento) REFERENCES departamentos (id)
    );

CREATE TABLE
    productos (
        id INT AUTO_INCREMENT PRIMARY KEY,
        nombre VARCHAR(100) NOT NULL,
        precio DECIMAL(8, 2)
    );

INSERT INTO
    departamentos (nombre, localidad)
VALUES
    ('Informática', 'Santiago'),
    ('Ventas', 'A Coruña'),
    ('Contabilidad', 'Vigo');

INSERT INTO
    empleados (
        nombre,
        puesto,
        salario,
        fecha_alta,
        id_departamento
    )
VALUES
    ('Ana Pérez', 'Analista', 2100.00, '2021-03-15', 1),
    (
        'Luis Gómez',
        'Programador',
        1850.00,
        '2022-09-01',
        1
    ),
    (
        'Marta Ruiz',
        'Comercial',
        1700.00,
        '2020-01-10',
        2
    ),
    (
        'Carlos Vidal',
        'Jefe de ventas',
        2400.00,
        '2019-05-20',
        2
    ),
    (
        'Sara López',
        'Contable',
        1650.00,
        '2023-02-01',
        3
    ),
    (
        'Pablo Castro',
        'Becario',
        900.00,
        '2024-10-01',
        NULL
    );

INSERT INTO
    productos (nombre, precio)
VALUES
    ('Teclado', 19.90),
    ('Ratón', 9.95),
    ('Monitor 24"', 129.00);