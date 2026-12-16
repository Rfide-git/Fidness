CREATE DATABASE IF NOT EXISTS fidness CHARACTER SET utf8mb4;
USE fidness;

CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    nombre_usuario VARCHAR(50) NOT NULL UNIQUE,
    contrasena_hash CHAR(64) NOT NULL
);

CREATE TABLE IF NOT EXISTS categorias (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(60) NOT NULL UNIQUE,
    descripcion VARCHAR(200) NOT NULL
);

CREATE TABLE IF NOT EXISTS ejercicios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion TEXT NOT NULL,
    instrucciones TEXT NOT NULL,
    id_categoria INT NOT NULL,
    FOREIGN KEY (id_categoria) REFERENCES categorias(id)
);

CREATE TABLE IF NOT EXISTS rutinas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    id_usuario INT NOT NULL,
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id)
);

CREATE TABLE IF NOT EXISTS rutina_ejercicio (
    id_rutina INT NOT NULL,
    id_ejercicio INT NOT NULL,
    posicion INT NOT NULL,
    PRIMARY KEY (id_rutina, posicion),
    FOREIGN KEY (id_rutina) REFERENCES rutinas(id),
    FOREIGN KEY (id_ejercicio) REFERENCES ejercicios(id)
);

INSERT INTO usuarios (nombre, nombre_usuario, contrasena_hash)
SELECT 'Fidelitas', 'fidelitas', SHA2('1234', 256)
WHERE NOT EXISTS (SELECT 1 FROM usuarios WHERE nombre_usuario = 'fidelitas');

INSERT IGNORE INTO categorias (nombre, descripcion) VALUES
('Pierna', 'Ejercicios de piernas'),
('Espalda', 'Ejercicios de espalda'),
('Brazo', 'Ejercicios de brazos');

SHOW TABLES;
SELECT nombre_usuario FROM usuarios;
SELECT nombre FROM categorias;
