-- Script de Base de Datos para Proyecto Keralty
-- Motor de BD: MySQL 8.0+
-- Descripcion: Creacion de base de datos y tablas para el sistema de usuarios y estudios

-- Crear base de datos
CREATE DATABASE IF NOT EXISTS keralty_db;
USE keralty_db;

CREATE TABLE usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(50) NOT NULL,
    documento VARCHAR(20) NOT NULL UNIQUE,
    fecha_nacimiento DATE NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Tabla estudios
CREATE TABLE estudios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    fecha_inicio DATE NOT NULL,
    fecha_fin DATE NOT NULL,
    horas INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Tabla estudios_has_usuario (relacion muchos a muchos)
CREATE TABLE estudios_has_usuario (
    estudios_id BIGINT NOT NULL,
    usuarios_id BIGINT NOT NULL,
    PRIMARY KEY (estudios_id, usuarios_id),
    FOREIGN KEY (estudios_id) REFERENCES estudios(id) ON DELETE CASCADE,
    FOREIGN KEY (usuarios_id) REFERENCES usuarios(id) ON DELETE CASCADE
);

-- Indices para mejorar rendimiento
CREATE INDEX idx_usuarios_email ON usuarios(email);
CREATE INDEX idx_usuarios_documento ON usuarios(documento);
CREATE INDEX idx_estudios_fechas ON estudios(fecha_inicio, fecha_fin);
CREATE INDEX idx_estudios_has_usuario_estudios ON estudios_has_usuario(estudios_id);
CREATE INDEX idx_estudios_has_usuario_usuarios ON estudios_has_usuario(usuarios_id);

-- Contrasena: 123456
INSERT INTO usuarios (nombre, apellido, documento, fecha_nacimiento, email, password) VALUES
('Santiago', 'Vela', '100597682', '2002-06-20', 'santiago.vela.caicedo312@gmail.com', '$2a$10$ID/CqB4co12Vuxxkcuj7kuVMELLYN2l7YXJaxaDDize3NhnbqEXC2');

INSERT INTO estudios (nombre, fecha_inicio, fecha_fin, horas) VALUES
('Curso de Java', '2024-01-15', '2024-01-19', 15),
('Curso de Spring Boot', '2024-01-22', '2024-01-26', 15),
('Curso de Angular', '2024-02-01', '2024-02-07', 21);

INSERT INTO estudios_has_usuario (estudios_id, usuarios_id) VALUES
(1, 1),
(2, 1),
(3, 1);