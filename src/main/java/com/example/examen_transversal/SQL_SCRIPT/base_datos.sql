DROP DATABASE IF EXISTS examen_transversal;
CREATE DATABASE examen_transversal;
USE examen_transversal;

CREATE TABLE operador (
id INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(100) NOT NULL,
rut VARCHAR(15) NOT NULL UNIQUE,
numero INT NOT NULL
);

CREATE TABLE avioneta (
id INT AUTO_INCREMENT PRIMARY KEY,
matricula VARCHAR(20) NOT NULL UNIQUE,
fabricante VARCHAR(100) NOT NULL,
modelo VARCHAR(100) NOT NULL,
ano_fabricacion INT NOT NULL,
horas_vuelo DOUBLE NOT NULL,
estado VARCHAR(50) NOT NULL,
plazas INT NOT NULL,
tipo_motor VARCHAR(50) NOT NULL,
rut_operador VARCHAR(15) NOT NULL,
FOREIGN KEY (rut_operador) REFERENCES operador(rut) ON DELETE CASCADE
);

CREATE TABLE helicoptero (
id INT AUTO_INCREMENT PRIMARY KEY,
matricula VARCHAR(20) NOT NULL UNIQUE,
fabricante VARCHAR(100) NOT NULL,
modelo VARCHAR(100) NOT NULL,
ano_fabricacion INT NOT NULL,
horas_vuelo DOUBLE NOT NULL,
estado VARCHAR(50) NOT NULL,
cantidad_aspas INT NOT NULL,
tren_aterrizaje VARCHAR(50) NOT NULL,
rut_operador VARCHAR(15) NOT NULL,
FOREIGN KEY (rut_operador) REFERENCES operador(rut) ON DELETE CASCADE
);

CREATE TABLE dron (
id INT AUTO_INCREMENT PRIMARY KEY,
matricula VARCHAR(20) NOT NULL UNIQUE,
fabricante VARCHAR(100) NOT NULL,
modelo VARCHAR(100) NOT NULL,
ano_fabricacion INT NOT NULL,
horas_vuelo DOUBLE NOT NULL,
estado VARCHAR(50) NOT NULL,
tiempo_vuelo INT NOT NULL,
categoria VARCHAR(50) NOT NULL,
rut_operador VARCHAR(15) NOT NULL,
FOREIGN KEY (rut_operador) REFERENCES operador(rut) ON DELETE CASCADE
);

INSERT INTO operador (nombre, rut, numero)
VALUES
('donkey kong', '18.456.789-2', 911112222),
('luigi bros', '19.234.567-K', 933334444),
('mario bros', '20.111.222-3', 955556666);

INSERT INTO avioneta (matricula, fabricante, modelo, ano_fabricacion, horas_vuelo, estado, plazas, tipo_motor, rut_operador)
VALUES
('CC-ABC', 'Cessna', 'Cessna 172', 2018, 450.5, 'Operativo', 4, 'Piston', '18.456.789-2');

INSERT INTO helicoptero (matricula, fabricante, modelo, ano_fabricacion, horas_vuelo, estado, cantidad_aspas, tren_aterrizaje, rut_operador)
VALUES
('CC-HEL', 'Bell', 'Bell 407', 2020, 1200.0, 'Operativo', 4, 'Esquies', '19.234.567-K');

INSERT INTO dron (matricula, fabricante, modelo, ano_fabricacion, horas_vuelo, estado, tiempo_vuelo, categoria, rut_operador)
VALUES
('DR-900', 'DJI', 'Matrice 300', 2024, 85.2, 'Operativo', 55, 'Industrial', '20.111.222-3');