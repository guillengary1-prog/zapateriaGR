CREATE DATABASE IF NOT EXISTS zapatesv_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE zapatesv_db;

CREATE TABLE IF NOT EXISTS marcas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    pais_origen VARCHAR(100),
    categoria VARCHAR(50)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS zapaterias (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    direccion VARCHAR(255) NOT NULL,
    departamento VARCHAR(100),
    municipio VARCHAR(100),
    telefono VARCHAR(20),
    tipo VARCHAR(50),
    horario VARCHAR(50),
    imagen_url VARCHAR(255),
    activa TINYINT(1) DEFAULT 1
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS productos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    zapateria_id BIGINT NOT NULL,
    marca_id BIGINT NOT NULL,
    modelo VARCHAR(150) NOT NULL,
    genero VARCHAR(20),
    tallas VARCHAR(20),
    precio DECIMAL(8,2) NOT NULL,
    disponible TINYINT(1) DEFAULT 1,
    imagen_url VARCHAR(255),
    FOREIGN KEY (zapateria_id) REFERENCES zapaterias(id) ON DELETE CASCADE,
    FOREIGN KEY (marca_id) REFERENCES marcas(id) ON DELETE CASCADE
) ENGINE=InnoDB;

INSERT INTO marcas (nombre, pais_origen, categoria) VALUES
('Nike','Estados Unidos','Deportiva'),('Adidas','Alemania','Deportiva'),
('Converse','Estados Unidos','Casual'),('Vans','Estados Unidos','Casual'),
('CAT','Estados Unidos','Trabajo');

INSERT INTO zapaterias (nombre, direccion, departamento, municipio, tipo, horario) VALUES
('MD El Salvador','Metrocentro, San Salvador','San Salvador','San Salvador','Mixta','9:00-20:00'),
('Hush Puppies Galerias','Galerias Escalon','San Salvador','San Salvador','Formal','10:00-20:00'),
('Payless Santa Tecla','Plaza Merliot, Santa Tecla','La Libertad','Santa Tecla','Mixta','9:00-19:00'),
('Sport Line Soyapango','Centro Comercial Unicentro','San Salvador','Soyapango','Deportiva','9:00-19:00'),
('Calzado Leon Mejicanos','Calle Principal, Mejicanos','San Salvador','Mejicanos','Casual','8:00-18:00');

INSERT INTO productos (zapateria_id, marca_id, modelo, genero, tallas, precio) VALUES
(1,1,'Air Max 90','Hombre','38-44',89.99),(1,2,'Superstar','Unisex','36-44',79.99),
(1,3,'Chuck Taylor All Star','Unisex','36-42',54.99),(2,1,'Revolution 6','Mujer','35-40',64.99),
(2,4,'Old Skool','Unisex','36-43',59.99),(3,2,'RunFalcon 3.0','Hombre','39-44',49.99),
(3,3,'One Star','Mujer','35-40',69.99),(3,5,'Colorado Boot','Hombre','39-45',94.99),
(4,1,'Air Force 1','Unisex','36-44',99.99),(4,2,'Samba OG','Hombre','38-44',84.99),
(5,4,'Slip-On Classic','Unisex','36-42',44.99),(5,3,'Run Star Hike','Mujer','35-40',74.99);
