DROP DATABASE IF EXISTS coleta_oleo;
CREATE DATABASE coleta_oleo;
USE coleta_oleo;

CREATE TABLE ponto_coleta (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    endereco VARCHAR(150) NOT NULL,
    bairro VARCHAR(80) NOT NULL,
    responsavel VARCHAR(100) NOT NULL,
    telefone VARCHAR(20) NOT NULL,
    capacidade_litros DOUBLE NOT NULL,
    horario VARCHAR(50) NOT NULL DEFAULT ''
);

CREATE TABLE morador (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) NOT NULL,
    telefone VARCHAR(20) NOT NULL,
    email VARCHAR(100) NOT NULL DEFAULT '',
    endereco VARCHAR(150) NOT NULL,
    ponto_coleta_id INT NOT NULL,
    FOREIGN KEY (ponto_coleta_id) REFERENCES ponto_coleta(id)
);

CREATE TABLE coleta (
    id INT AUTO_INCREMENT PRIMARY KEY,
    ponto_coleta_id INT NOT NULL,
    data DATE NOT NULL,
    volume_litros DOUBLE NOT NULL,
    tipo_recipiente VARCHAR(30) NOT NULL,
    coletor VARCHAR(100) NOT NULL,
    observacao VARCHAR(200) NOT NULL DEFAULT '',
    FOREIGN KEY (ponto_coleta_id) REFERENCES ponto_coleta(id)
);

CREATE TABLE usuario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    login VARCHAR(50) NOT NULL UNIQUE,
    senha_hash CHAR(64) NOT NULL,
    perfil ENUM('ADMIN','OPERADOR') NOT NULL,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL DEFAULT '',
    ativo BOOLEAN NOT NULL DEFAULT TRUE
);

INSERT INTO usuario (login, senha_hash, perfil, nome, email) VALUES
('admin',    SHA2('admin123', 256),    'ADMIN',    'Administrador', 'admin@coletaoleo.com'),
('operador', SHA2('operador123', 256), 'OPERADOR', 'Operador',      '');

INSERT INTO ponto_coleta (nome, endereco, bairro, responsavel, telefone, capacidade_litros, horario)
VALUES ('Ecoponto Central', 'Rua das Flores, 100', 'Centro', 'Maria Souza', '(11) 91234-5678', 200.0, '08:00 - 18:00');
