-- sql/init.sql
CREATE DATABASE IF NOT EXISTS inventario_perecederos CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE inventario_perecederos;

-- Tabla productos
CREATE TABLE IF NOT EXISTS productos (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(255) NOT NULL,
  sku VARCHAR(100),
  descripcion TEXT,
  creado_en TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- Tabla entradas_inventario (lotes)
CREATE TABLE IF NOT EXISTS entradas_inventario (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  producto_id BIGINT NOT NULL,
  cantidad INT NOT NULL,
  cantidad_restante INT NOT NULL,
  fecha_vencimiento DATE NOT NULL,
  creado_en TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (producto_id) REFERENCES productos(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- Tabla salidas_inventario (histórico de salidas)
CREATE TABLE IF NOT EXISTS salidas_inventario (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  producto_id BIGINT NOT NULL,
  cantidad INT NOT NULL,
  nota VARCHAR(255),
  creado_en TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (producto_id) REFERENCES productos(id) ON DELETE CASCADE
) ENGINE=InnoDB;

