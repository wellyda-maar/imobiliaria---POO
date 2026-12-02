CREATE DATABASE IF NOT EXISTS imobiliaria_db;

USE imobiliaria_db;


-- =====================================================
-- TABELA DE ENDEREÇOS
-- =====================================================

CREATE TABLE endereco (
    id INT AUTO_INCREMENT PRIMARY KEY,
    rua VARCHAR(255),
    numero VARCHAR(50),
    bairro VARCHAR(255),
    cidade VARCHAR(255),
    cep VARCHAR(20)
);


-- =====================================================
-- TABELA DE CLIENTES
-- =====================================================

CREATE TABLE cliente (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    email VARCHAR(255),

    endereco_id INT UNIQUE,

    CONSTRAINT fk_cliente_endereco
        FOREIGN KEY (endereco_id)
        REFERENCES endereco(id)
);


-- =====================================================
-- TABELA DE CORRETORES
-- =====================================================

CREATE TABLE corretor (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    creci VARCHAR(50)
);


-- =====================================================
-- TABELA DE IMÓVEIS
-- =====================================================

CREATE TABLE imovel (
    id INT AUTO_INCREMENT PRIMARY KEY,
    endereco_id INT,
    valor DECIMAL(15,2),
    disponivel BOOLEAN DEFAULT TRUE,

    CONSTRAINT fk_imovel_endereco
        FOREIGN KEY (endereco_id)
        REFERENCES endereco(id)
);


-- =====================================================
-- TABELA DE CASAS
-- =====================================================

CREATE TABLE casa (
    id INT PRIMARY KEY,
    numero_quartos INT,

    CONSTRAINT fk_casa_imovel
        FOREIGN KEY (id)
        REFERENCES imovel(id)
);


-- =====================================================
-- TABELA DE APARTAMENTOS
-- =====================================================

CREATE TABLE apartamento (
    id INT PRIMARY KEY,
    andar INT,
    numero INT,
    taxa_condominio DECIMAL(15,2),
    elevador BOOLEAN,

    CONSTRAINT fk_apartamento_imovel
        FOREIGN KEY (id)
        REFERENCES imovel(id)
);


-- =====================================================
-- TABELA DE CONTRATOS
-- =====================================================

CREATE TABLE contrato (
    id INT AUTO_INCREMENT PRIMARY KEY,

    tipo_contrato ENUM('VENDA', 'ALUGUEL'),

    cliente_id BIGINT NOT NULL,
    corretor_id INT NOT NULL,
    imovel_id INT NOT NULL,

    valor_total DECIMAL(15,2),

    data_inicio VARCHAR(50),
    data_fim VARCHAR(50),

    ativo BOOLEAN DEFAULT TRUE,

    CONSTRAINT fk_contrato_cliente
        FOREIGN KEY (cliente_id)
        REFERENCES cliente(id),

    CONSTRAINT fk_contrato_corretor
        FOREIGN KEY (corretor_id)
        REFERENCES corretor(id),

    CONSTRAINT fk_contrato_imovel
        FOREIGN KEY (imovel_id)
        REFERENCES imovel(id)
);