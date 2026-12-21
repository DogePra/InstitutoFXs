-- Script SQL para el sistema academico Instituto (JavaFX + MySQL)
-- Basado en Anexos A y B del PDF, ampliado a los minimos solicitados.
-- Ejecutar en phpMyAdmin (pestana SQL). Requiere MySQL 8.0.16 o superior.
-- Datos ficticios solo para uso academico.

CREATE DATABASE IF NOT EXISTS instituto CHARACTER SET utf8mb4;
USE instituto;

-- =========================
-- TABLAS (Anexo A)
-- =========================
CREATE TABLE IF NOT EXISTS estudiantes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    carrera VARCHAR(100) NOT NULL,
    edad INT NOT NULL,
    promedio DECIMAL(5,2) NOT NULL
);

CREATE TABLE IF NOT EXISTS asignaturas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    creditos INT NOT NULL
);

CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(50) NOT NULL UNIQUE,
    contrasena VARCHAR(255) NOT NULL,
    perfil ENUM('ESTUDIANTE','PROFESOR') NOT NULL,
    estudiante_id INT UNIQUE,
    FOREIGN KEY (estudiante_id) REFERENCES estudiantes(id),
    CHECK ((perfil='ESTUDIANTE' AND estudiante_id IS NOT NULL)
        OR (perfil='PROFESOR' AND estudiante_id IS NULL))
);

CREATE TABLE IF NOT EXISTS notas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    estudiante_id INT NOT NULL,
    asignatura_id INT NOT NULL,
    profesor_id INT NOT NULL,
    calificacion DECIMAL(4,2) NOT NULL,
    FOREIGN KEY (estudiante_id) REFERENCES estudiantes(id),
    FOREIGN KEY (asignatura_id) REFERENCES asignaturas(id),
    FOREIGN KEY (profesor_id) REFERENCES usuarios(id),
    CHECK (calificacion BETWEEN 0 AND 10),
    UNIQUE (estudiante_id, asignatura_id)
);

-- =========================
-- DATOS INICIALES (Anexo B + ampliacion del estudiante)
-- Minimos: 8 estudiantes, 6 asignaturas, 10 usuarios (8 estudiantes y 2 profesores), 15 notas
-- =========================

-- 8 estudiantes (5 del anexo + 3 adicionales)
INSERT INTO estudiantes (id, nombre, apellido, carrera, edad, promedio) VALUES
(1, 'Ana',    'Lopez',   'Software', 20, 9.20),
(2, 'Luis',   'Perez',   'Redes',    21, 8.00),
(3, 'Maria',  'Torres',  'Software', 19, 9.25),
(4, 'Diego',  'Vera',    'Redes',    22, 8.50),
(5, 'Sofia',  'Ruiz',    'Software', 20, 9.00),
(6, 'Carlos', 'Mendoza', 'Software', 23, 7.80),
(7, 'Valeria','Castro',  'Redes',    20, 8.90),
(8, 'Jorge',  'Salazar', 'Software', 21, 8.40);

-- 6 asignaturas (5 del anexo + 1 adicional)
INSERT INTO asignaturas (id, nombre, creditos) VALUES
(1, 'Programacion Orientada a Objetos', 4),
(2, 'Sistemas Operativos',              3),
(3, 'Base de Datos',                     4),
(4, 'Desarrollo de Software',            3),
(5, 'Redes',                             3),
(6, 'Matematicas Discretas',             4);

-- 10 usuarios: 8 estudiantes + 2 profesores
-- Contrasenas con SHA2 (solo fines academicos, como indica el PDF)
INSERT INTO usuarios (id, usuario, contrasena, perfil, estudiante_id) VALUES
(1,  'ana',      SHA2('ana123',256),    'ESTUDIANTE', 1),
(2,  'luis',     SHA2('luis123',256),   'ESTUDIANTE', 2),
(3,  'maria',    SHA2('maria123',256),  'ESTUDIANTE', 3),
(4,  'profesor', SHA2('profe123',256),  'PROFESOR',   NULL),
(5,  'profesor2',SHA2('profe456',256),  'PROFESOR',   NULL),
(6,  'diego',    SHA2('diego123',256),  'ESTUDIANTE', 4),
(7,  'sofia',    SHA2('sofia123',256),  'ESTUDIANTE', 5),
(8,  'carlos',   SHA2('carlos123',256), 'ESTUDIANTE', 6),
(9,  'valeria',  SHA2('valeria123',256),'ESTUDIANTE', 7),
(10, 'jorge',    SHA2('jorge123',256),  'ESTUDIANTE', 8);

-- 15 notas (5 del anexo + 10 adicionales)
INSERT INTO notas (estudiante_id, asignatura_id, profesor_id, calificacion) VALUES
(1, 1, 4, 9.50),
(2, 1, 4, 8.00),
(3, 2, 5, 9.25),
(1, 3, 5, 9.20),
(2, 2, 5, 8.75),
(3, 1, 4, 9.00),
(4, 1, 4, 8.50),
(4, 3, 5, 8.75),
(5, 2, 5, 9.10),
(5, 4, 4, 8.80),
(6, 1, 4, 7.50),
(6, 5, 5, 8.00),
(7, 3, 5, 9.40),
(7, 6, 4, 8.60),
(8, 2, 5, 8.30);

-- Consultas de verificacion
SELECT * FROM estudiantes;
SELECT * FROM asignaturas;
SELECT id, usuario, perfil, estudiante_id FROM usuarios;
SELECT * FROM notas;
