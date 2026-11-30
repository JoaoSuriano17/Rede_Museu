DROP DATABASE IF EXISTS rede_museu;
CREATE DATABASE rede_museu CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE rede_museu;

CREATE TABLE curador (
 id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
 nome VARCHAR(255) NOT NULL,
 salario INT NOT NULL,
 formacao VARCHAR(255)
);
CREATE TABLE museu (
 id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
 nome VARCHAR(175) NOT NULL,
 logradouro VARCHAR(255) NOT NULL,
 numero INT NOT NULL,
 cep CHAR(8) NOT NULL,
 descricao TEXT
);
CREATE TABLE exposicao (
 id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
 titulo VARCHAR(200) NOT NULL,
 descricao TEXT,
 data_inicio DATE NOT NULL,
 data_termino DATE NOT NULL,
 id_curador BIGINT NOT NULL,
 id_museu BIGINT NOT NULL,
 CONSTRAINT fk_exposicao_curador FOREIGN KEY (id_curador) REFERENCES curador(id),
 CONSTRAINT fk_exposicao_museu FOREIGN KEY (id_museu) REFERENCES museu(id),
 CONSTRAINT ck_periodo_exposicao CHECK (data_termino >= data_inicio)
);
CREATE TABLE obra (
 id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
 titulo VARCHAR(255) NOT NULL,
 ano INT NOT NULL,
 movimento VARCHAR(120) NOT NULL,
 designacao VARCHAR(80) NOT NULL,
 altura DOUBLE NOT NULL,
 comprimento DOUBLE NOT NULL,
 profundidade DOUBLE NULL,
 artista VARCHAR(150) NOT NULL,
 id_exposicao BIGINT NOT NULL,
 CONSTRAINT fk_obra_exposicao FOREIGN KEY (id_exposicao) REFERENCES exposicao(id),
 CONSTRAINT ck_designacao_obra CHECK (designacao IN ('Pintura','Escultura','Audiovisual','Ambiente','Gravura'))
);
CREATE TABLE premio (
 id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
 titulo VARCHAR(255) NOT NULL,
 ano INT NOT NULL,
 honorifico VARCHAR(100),
 id_exposicao BIGINT NOT NULL,
 CONSTRAINT uq_premio_exposicao UNIQUE (id_exposicao),
 CONSTRAINT fk_premio_exposicao FOREIGN KEY (id_exposicao) REFERENCES exposicao(id)
);

INSERT INTO curador(nome,salario,formacao) VALUES
('cassio1',1000,'belas artes'),('cassio2',1000,'belas artes'),('cassio3',1000,'belas artes');
INSERT INTO museu(nome,logradouro,numero,cep,descricao) VALUES
('MASP','Avenida Paulista',123,'12345678','Museu de Arte de São Paulo'),
('Museu de Arte Contemporânea','Avenida Central',321,'87654321','Museu de arte contemporânea');
INSERT INTO exposicao(titulo,descricao,data_inicio,data_termino,id_curador,id_museu) VALUES
('A arte de X','Obras marcadas por X.','2026-03-04','2026-04-03',1,1),
('A arte de Y','Obras marcadas por Y.','2026-03-04','2026-04-03',1,2),
('A arte de Z','Obras marcadas por Z.','2026-03-04','2026-04-03',2,1);
INSERT INTO obra(titulo,ano,movimento,designacao,altura,comprimento,profundidade,id_exposicao,artista) VALUES
('Cenário I',2020,'Neo-impressionismo','Pintura',89.2,240.7,NULL,1,'Leonardo'),
('Cenário II',2020,'Realismo','Gravura',89.2,40.7,NULL,1,'Leonardo'),
('Cenário III',2020,'Barroco','Pintura',89.2,120.7,NULL,2,'Leonardo'),
('Forma I',2020,'Classicismo','Escultura',89.2,240.4,90,1,'Leonardo'),
('Forma II',2020,'Classicismo','Escultura',89.2,240.7,90,2,'Leonardo'),
('Forma III',2020,'Classicismo','Escultura',89.2,240.7,90,1,'Leonardo'),
('Figura I',2020,'Simbolismo','Pintura',89.2,60,NULL,3,'Leonardo'),
('Figura II',2020,'Simbolismo','Pintura',89.2,60,NULL,2,'Leonardo');
-- Um prêmio por exposição: cada id_exposicao aparece no máximo uma vez.
INSERT INTO premio(titulo,ano,honorifico,id_exposicao) VALUES
('Prêmio A',2026,'Exposição com melhor curadoria',2),
('Prêmio B',2026,'Exposição mais S',3);
