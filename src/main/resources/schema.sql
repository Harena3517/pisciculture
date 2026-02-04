-- Base de données : bd_poisson
-- Script de création des tables

-- Supprimer les tables si elles existent (dans l'ordre inverse des dépendances)
DROP TABLE IF EXISTS t_evolution_poids CASCADE;
DROP TABLE IF EXISTS t_reste_nutriment CASCADE;
DROP TABLE IF EXISTS t_plat_donne CASCADE;
DROP TABLE IF EXISTS t_plat CASCADE;
DROP TABLE IF EXISTS t_date_entree CASCADE;
DROP TABLE IF EXISTS t_poisson CASCADE;
DROP TABLE IF EXISTS t_etang CASCADE;
DROP TABLE IF EXISTS t_aliment CASCADE;
DROP TABLE IF EXISTS t_race CASCADE;

CREATE DATABASE bd_poisson ;
\c bd_poisson;
-- Table Race
CREATE TABLE t_race (
    id SERIAL PRIMARY KEY,
    nom VARCHAR(100) NOT NULL UNIQUE,
    prix_vente DECIMAL(10,2) NOT NULL,
    prix_achat DECIMAL(10,2) NOT NULL,
    poid_max DECIMAL(10,2) NOT NULL,
    capacite_augmentation DECIMAL(10,2) NOT NULL,
    besoin_proteine DECIMAL(10,2) NOT NULL,
    besoin_glucide DECIMAL(10,2) NOT NULL
);

-- Table Étang
CREATE TABLE t_etang (
    id SERIAL PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    capacite INT NOT NULL
);

-- Table Aliment
CREATE TABLE t_aliment (
    id SERIAL PRIMARY KEY,
    nom VARCHAR(100) NOT NULL UNIQUE,
    prix_achat DECIMAL(10,2) NOT NULL,
    pourcent_apport_proteine DECIMAL(5,2) NOT NULL,
    pourcent_apport_glucide DECIMAL(5,2) NOT NULL
);

-- Table Poisson
CREATE TABLE t_poisson (
    id SERIAL PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    id_race INT NOT NULL,
    poid_initial DECIMAL(10,2) NOT NULL,
    id_etang INT NOT NULL,
    FOREIGN KEY (id_race) REFERENCES t_race(id),
    FOREIGN KEY (id_etang) REFERENCES t_etang(id)
);

-- Table Date_entree
CREATE TABLE t_date_entree (
    id SERIAL PRIMARY KEY,
    id_poisson INT NOT NULL,
    date_entree DATE NOT NULL,
    FOREIGN KEY (id_poisson) REFERENCES t_poisson(id),
    UNIQUE(id_poisson)
);

-- Table Plat
CREATE TABLE t_plat (
    id SERIAL PRIMARY KEY,
    id_aliment INT NOT NULL,
    poids DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (id_aliment) REFERENCES t_aliment(id)
);

-- Table Plat_donne
CREATE TABLE t_plat_donne (
    id SERIAL PRIMARY KEY,
    id_plat INT NOT NULL,
    date_donne DATE NOT NULL,
    id_etang INT NOT NULL,
    FOREIGN KEY (id_plat) REFERENCES t_plat(id),
    FOREIGN KEY (id_etang) REFERENCES t_etang(id)
);

-- Table Evolution_poids
CREATE TABLE t_evolution_poids (
    id SERIAL PRIMARY KEY,
    id_poisson INT NOT NULL,
    date_calcule DATE NOT NULL,
    poids DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (id_poisson) REFERENCES t_poisson(id),
    UNIQUE(id_poisson, date_calcule)
);

-- Table Reste_nutriment
CREATE TABLE t_reste_nutriment (
    id SERIAL PRIMARY KEY,
    id_etang INT NOT NULL,
    proteine_reste DECIMAL(10,2) DEFAULT 0,
    glucide_reste DECIMAL(10,2) DEFAULT 0,
    date_maj DATE NOT NULL,
    FOREIGN KEY (id_etang) REFERENCES t_etang(id),
    UNIQUE(id_etang)
);

-- Insertion de données de test
INSERT INTO t_race (nom, prix_vente, prix_achat, poid_max, capacite_augmentation, besoin_proteine, besoin_glucide) 
VALUES 
    ('Carpe', 12000, 3000, 2000, 10, 2, 4),
    ('Tilapia', 10000, 4000, 1500, 6, 4, 4);

INSERT INTO t_etang (nom, capacite) 
VALUES 
    ('Etang1', 150),
    ('Etang2', 200);

INSERT INTO t_aliment (nom, prix_achat, pourcent_apport_proteine, pourcent_apport_glucide) 
VALUES 
    ('Carotte', 2000, 10, 10),
    ('Maïs', 1500, 8, 12);

INSERT INTO t_poisson (nom, id_race, poid_initial, id_etang) 
VALUES 
    ('P1', 1, 150, 1),
    ('P2', 1, 150, 1),
    ('P3', 1, 150, 1),
    ('P4', 1, 150, 1),
    ('P5', 1, 150, 1),
    ('P6', 1, 150, 1),
    ('P7', 1, 150, 1),
    ('P8', 1, 150, 1),
    ('P9', 1, 150, 1),
    ('P10', 1, 150, 1);

INSERT INTO t_date_entree (id_poisson, date_entree)
VALUES 
    (1, '2026-01-01'),
    (2, '2026-01-01'),
    (3, '2026-01-01'),
    (4, '2026-01-01'),
    (5, '2026-01-01'),
    (6, '2026-01-01'),
    (7, '2026-01-01'),
    (8, '2026-01-01'),
    (9, '2026-01-01'),
    (10, '2026-01-01');

INSERT INTO t_plat (id_aliment, poids) 
VALUES 
    (1, 5000);
    (2, 1000)

INSERT INTO t_plat_donne (id_plat, date_donne, id_etang) 
VALUES 
    (1, '2026-02-02', 1);

-- Initialiser les restes de nutriments pour tous les étangs
INSERT INTO t_reste_nutriment (id_etang, proteine_reste, glucide_reste, date_maj)
SELECT id, 0, 0, CURRENT_DATE FROM t_etang;
