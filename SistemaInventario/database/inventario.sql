-- =========================================================
-- SistemaInventario - Script de creacion de base de datos
-- Base de datos: inventario
-- Motor: MySQL 8.x
-- =========================================================

DROP DATABASE IF EXISTS inventario;

CREATE DATABASE inventario
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;

USE inventario;

-- =========================================================
-- Tabla: producto
-- =========================================================
DROP TABLE IF EXISTS producto;

CREATE TABLE producto (
    id_producto INT AUTO_INCREMENT PRIMARY KEY,
    nombre      VARCHAR(100)  NOT NULL,
    descripcion VARCHAR(255)  NOT NULL,
    precio      DECIMAL(10,2) NOT NULL,
    stock       INT           NOT NULL,
    CONSTRAINT chk_precio CHECK (precio >= 0),
    CONSTRAINT chk_stock  CHECK (stock  >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =========================================================
-- Datos de prueba (10 registros)
-- =========================================================
INSERT INTO producto (nombre, descripcion, precio, stock) VALUES
    ('Laptop Lenovo IdeaPad 3',  'Portatil 15.6" Ryzen 5 8GB RAM 512GB SSD',        2450.00, 12),
    ('Mouse Logitech G203',      'Mouse gamer RGB 8000 DPI',                        180.50, 35),
    ('Teclado Mecanico Redragon','Teclado mecanico switch azul retroiluminado',      350.00, 20),
    ('Monitor Samsung 24"',      'Monitor LED Full HD 75Hz',                       1120.75,  8),
    ('Audifonos HyperX Cloud',   'Audifonos gamer con microfono diadema cerrada',    590.00, 15),
    ('Disco SSD Kingston 480GB', 'Unidad de estado solido SATA 2.5"',                420.00, 25),
    ('Memoria RAM 8GB DDR4',     'Modulo DDR4 2666MHz Kingston',                     280.00, 30),
    ('Webcam Logitech C920',     'Camara web Full HD 1080p con microfono',          720.00, 10),
    ('Impresora HP DeskJet 2774','Impresora multifuncional inalambrica WiFi',        880.00,  6),
    ('Router TP-Link AC1200',    'Router inalambrico doble banda Gigabit',           460.00, 18);
