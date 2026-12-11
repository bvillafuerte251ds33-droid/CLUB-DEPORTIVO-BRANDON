-- Esquema de referencia para una futura API PHP/Laravel + MySQL.
-- La aplicación Android de esta entrega usa SQLite local para funcionar sin servidor.
CREATE DATABASE IF NOT EXISTS club_deportivo CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE club_deportivo;
CREATE TABLE IF NOT EXISTS personas (
  dni CHAR(8) PRIMARY KEY,
  nombre VARCHAR(80) NOT NULL,
  apellidos VARCHAR(120) NOT NULL,
  fecha_nacimiento DATE NULL,
  activo TINYINT(1) NOT NULL DEFAULT 1,
  tipo ENUM('JUGADOR','DELEGADO','AMBOS') NOT NULL DEFAULT 'JUGADOR',
  posicion VARCHAR(40) NULL,
  foto_url VARCHAR(500) NULL,
  telefono VARCHAR(20) NULL,
  correo VARCHAR(150) NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS usuarios (
  id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  dni CHAR(8) NULL UNIQUE,
  email VARCHAR(150) NOT NULL UNIQUE,
  password_hash VARCHAR(255) NOT NULL,
  rol ENUM('ADMIN','DELEGADO','JUGADOR') NOT NULL,
  activo TINYINT(1) NOT NULL DEFAULT 1,
  debe_cambiar_clave TINYINT(1) NOT NULL DEFAULT 1,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  CONSTRAINT fk_usuario_persona FOREIGN KEY (dni) REFERENCES personas(dni) ON DELETE SET NULL
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS equipos (
  id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(100) NOT NULL UNIQUE,
  categoria VARCHAR(50) NOT NULL,
  delegado_dni CHAR(8) NULL,
  activo TINYINT(1) NOT NULL DEFAULT 1,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_equipo_delegado FOREIGN KEY (delegado_dni) REFERENCES personas(dni) ON DELETE SET NULL
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS campeonatos (
  id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(120) NOT NULL,
  temporada VARCHAR(20) NOT NULL,
  fecha_inicio DATE NOT NULL,
  fecha_fin DATE NOT NULL,
  descripcion TEXT NULL,
  estado ENUM('ACTIVO','FINALIZADO','CANCELADO') NOT NULL DEFAULT 'ACTIVO',
  UNIQUE KEY uq_campeonato_temporada (nombre, temporada),
  CHECK (fecha_fin >= fecha_inicio)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS inscripciones (
  id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  equipo_id BIGINT UNSIGNED NOT NULL,
  campeonato_id BIGINT UNSIGNED NOT NULL,
  fecha_inscripcion DATE NOT NULL,
  estado ENUM('PENDIENTE','APROBADA','RECHAZADA') NOT NULL DEFAULT 'PENDIENTE',
  usuario_id BIGINT UNSIGNED NULL,
  UNIQUE KEY uq_inscripcion_equipo_campeonato (equipo_id, campeonato_id),
  CONSTRAINT fk_inscripcion_equipo FOREIGN KEY (equipo_id) REFERENCES equipos(id) ON DELETE RESTRICT,
  CONSTRAINT fk_inscripcion_campeonato FOREIGN KEY (campeonato_id) REFERENCES campeonatos(id) ON DELETE RESTRICT,
  CONSTRAINT fk_inscripcion_usuario FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE SET NULL
) ENGINE=InnoDB;
