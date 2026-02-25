-- Crea la base de datos
CREATE DATABASE IF NOT EXISTS login;
USE login;

-- Elimina la tabla si ya existe
DROP TABLE IF EXISTS usuarios;

-- Crea la tabla usuarios
CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    correo VARCHAR(100) NOT NULL,
    contraseña VARCHAR(100) NOT NULL,
    rol ENUM('cliente', 'empleado', 'admin') NOT NULL
);

-- Inserta usuarios de ejemplo
INSERT INTO usuarios (correo, contraseña, rol) VALUES
('cliente@ejemplo.com', '1234', 'cliente'),
('empleado@ejemplo.com', '1234', 'empleado'),
('admin@ejemplo.com', '1234', 'admin');