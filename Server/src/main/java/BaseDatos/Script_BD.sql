DROP DATABASE IF EXISTS WORK_OCLOCK;

CREATE OR REPLACE DATABASE WORK_OCLOCK CHARACTER SET UTF8MB4 COLLATE 'utf8mb4_spanish_ci';

USE work_oclock;

CREATE OR REPLACE TABLE empleados(
id_empleado VARCHAR(6) PRIMARY KEY,
nombre_apellidos VARCHAR(50) NOT NULL,
clave VARCHAR(4) NOT NULL,
hora_inicio VARCHAR(6),
trabajando BOOLEAN,
horas_extra INTEGER 
);

INSERT INTO empleados (id_empleado, nombre_apellidos, clave, hora_inicio, trabajando, horas_extra)
VALUES 
('123456', 'Juan Pérez', '5678', '08:00', False, 20);

CREATE OR REPLACE TABLE fichajes(
id_fichaje VARCHAR(15) PRIMARY KEY,
id_empleado VARCHAR(6),
tipo_fichaje VARCHAR(10),
año INTEGER NOT NULL,
mes INTEGER NOT NULL,
dia INTEGER NOT NULL,
hora_fichaje VARCHAR(6) NOT NULL,
sumatorio_horas INTEGER,
CONSTRAINT fk_type FOREIGN KEY (id_empleado) REFERENCES empleados(id_empleado));