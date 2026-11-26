DROP DATABASE IF EXISTS examen_transversal;
CREATE DATABASE examen_transversal;
USE examen_transversal;

CREATE TABLE operador (
id INT AUTO_INCREMENT PRIMARY KEY,
rut VARCHAR(15) NOT NULL UNIQUE,
nombre VARCHAR(100) NOT NULL,
licencia VARCHAR(50) NOT NULL);

CREATE TABLE aeronave (
id INT AUTO_INCREMENT PRIMARY KEY,
matricula VARCHAR(20) NOT NULL UNIQUE,
modelo VARCHAR(100) NOT NULL,
tipo VARCHAR(30) NOT NULL,
horas_vuelo DOUBLE NOT NULL,
capacidad_pasajeros INT DEFAULT 0,
cantidad_helices INT DEFAULT 0,
autonomia_minutos INT DEFAULT 0,
operador_id INT,
FOREIGN KEY (operador_id) REFERENCES operador(id) ON DELETE SET NULL);

INSERT INTO operador (rut, nombre, licencia)
VALUES
('18.456.789-2', 'donkey kong', 'PIL-001'),
('19.234.567-K', 'luigi bros', 'PIL-002'),
('20.111.222-3', 'mario bros', 'PIL-003');

INSERT INTO aeronave (matricula, modelo, tipo, horas_vuelo, capacidad_pasajeros, cantidad_helices, autonomia_minutos, operador_id)
VALUES
('CC-ABC', 'Cessna 172', 'Avioneta', 450.5, 4, 0, 0, 1),
('CC-HEL', 'Bell 407', 'Helicoptero', 1200.0, 0, 4, 0, 2),
('DR-900', 'DJI Matrice 300', 'Dron', 85.2, 0, 0, 55, 3);