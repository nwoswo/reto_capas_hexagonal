
CREATE TABLE IF NOT EXISTS alumnos (
    id BIGINT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(50) NOT NULL,
    estado VARCHAR(20) NOT NULL,
    edad INTEGER NOT NULL
);


MERGE INTO alumnos (id, nombre, apellido, estado, edad) 
KEY (id) 
VALUES 
    (1, 'Juan', 'Pérez', 'ACTIVO', 25),
    (2, 'María', 'García', 'ACTIVO', 22),
    (3, 'Carlos', 'López', 'INACTIVO', 30);
