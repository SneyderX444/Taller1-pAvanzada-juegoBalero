-- Script de creación de BD - Sistema Minipigs
-- Ejecutar antes de iniciar la aplicación

CREATE DATABASE IF NOT EXISTS minipigs_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE minipigs_db;

CREATE TABLE IF NOT EXISTS minipigs (
    codigo          VARCHAR(20)  NOT NULL,
    nombre          VARCHAR(100) NOT NULL,
    genero          VARCHAR(10)  NOT NULL,
    id_microchip    VARCHAR(50)  NOT NULL UNIQUE,
    raza            VARCHAR(50),
    color           VARCHAR(50),
    peso            DECIMAL(6,2) DEFAULT 0.0,
    altura          DECIMAL(6,2) DEFAULT 0.0,
    caracteristica1 VARCHAR(100),
    caracteristica2 VARCHAR(100),
    url_foto        VARCHAR(255),
    PRIMARY KEY (codigo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
