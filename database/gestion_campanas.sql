-- Base de datos del módulo de gestión de campañas
-- Proyecto: Heineken
-- Evidencia: GA7-220501096-AA2-EV01

CREATE DATABASE IF NOT EXISTS gestion_campanas;

USE gestion_campanas;

CREATE TABLE IF NOT EXISTS campanas (
    id_campana INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    marca VARCHAR(100) NOT NULL,
    fecha_inicio DATE NOT NULL,
    fecha_fin DATE NOT NULL,
    presupuesto DECIMAL(15,2) NOT NULL,
    estado VARCHAR(30) NOT NULL
);

-- Registro de ejemplo con datos ficticios

INSERT INTO campanas (
    nombre,
    marca,
    fecha_inicio,
    fecha_fin,
    presupuesto,
    estado
)
VALUES (
    'Campaña Digital Heineken',
    'Heineken',
    '2026-01-01',
    '2026-03-31',
    50000000.00,
    'Finalizada'
);