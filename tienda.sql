-- Script SQL para la base de datos 'tienda'

CREATE DATABASE IF NOT EXISTS tienda;
USE tienda;

-- Tabla de usuarios para el login
CREATE TABLE IF NOT EXISTS usuario (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(30) NOT NULL UNIQUE,
    clave VARCHAR(30) NOT NULL
);

-- Tabla de compras
CREATE TABLE IF NOT EXISTS compra (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    producto VARCHAR(50) NOT NULL,
    cantidad INT NOT NULL,
    precio DOUBLE NOT NULL
);

-- Usuario de prueba
INSERT INTO usuario (usuario, clave) VALUES
('admin', '1234');

-- Registros de prueba iniciales
INSERT INTO compra (producto, cantidad, precio) VALUES
('Teclado', 2, 15000),
('Mouse', 5, 8000),
('Monitor', 1, 120000);
