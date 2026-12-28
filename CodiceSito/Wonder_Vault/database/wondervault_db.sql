-- ============================================================
--  WONDERVAULT - Database MySQL
--  E-commerce ufficiale di prodotti Disney
-- ============================================================

-- 1. Creazione del database
DROP SCHEMA IF EXISTS wondervault_db;
CREATE DATABASE IF NOT EXISTS wondervault_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE wondervault_db;

-- 2. Tabella Utenti (Clienti e Amministratori)
CREATE TABLE utenti (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    cognome VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL, -- Qui andrà salvata la password criptata
    ruolo ENUM('admin', 'cliente') DEFAULT 'cliente',
    data_registrazione DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- 3. Tabella Prodotti (Il catalogo WonderVault: abbigliamento, collezionismo, accessori, peluche...)
CREATE TABLE prodotti (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descrizione TEXT,
    prezzo DECIMAL(10,2) NOT NULL, -- Formato perfetto per la valuta (es. 29.90)
    quantita_magazzino INT DEFAULT 0,
    immagine_url VARCHAR(255),
    categoria VARCHAR(50), -- es. 'Abbigliamento', 'Collezionismo', 'Accessori', 'Peluche'
    franchise VARCHAR(50) NOT NULL DEFAULT 'Disney', -- es. 'Disney', 'Marvel', 'Star Wars', 'Pixar'
    badge VARCHAR(50) DEFAULT NULL, -- Etichetta mostrata sulla card (es. 'Novità', 'Esclusiva')
    eliminato BOOLEAN DEFAULT FALSE
);

-- 4. Tabella Ordini (Lo storico degli acquisti dei prodotti Disney)
CREATE TABLE ordini (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_utente INT NOT NULL,
    data_ordine DATETIME DEFAULT CURRENT_TIMESTAMP,
    totale DECIMAL(10,2) NOT NULL,
    indirizzo VARCHAR(255) NOT NULL,
    citta VARCHAR(100) NOT NULL,
    cap VARCHAR(10) NOT NULL,
    metodo_pagamento VARCHAR(50) NOT NULL,
    stato ENUM('In elaborazione', 'Spedito', 'Consegnato', 'Annullato') DEFAULT 'In elaborazione',
    FOREIGN KEY (id_utente) REFERENCES utenti(id) ON DELETE CASCADE
);

-- 5. Tabella Dettaglio Ordini (Cosa c'è dentro ogni ordine)
CREATE TABLE dettaglio_ordini (
    id_ordine INT NOT NULL,
    id_prodotto INT NOT NULL,
    quantita INT NOT NULL,
    prezzo_acquisto DECIMAL(10,2) NOT NULL, -- Congela il prezzo al momento dell'acquisto
    PRIMARY KEY (id_ordine, id_prodotto),
    FOREIGN KEY (id_ordine) REFERENCES ordini(id) ON DELETE CASCADE,
    FOREIGN KEY (id_prodotto) REFERENCES prodotti(id)
);

-- 6. Tabella Richieste Su Misura (Le creazioni Disney personalizzate: peluche con nome, statue, gadget...)
CREATE TABLE richieste_su_misura (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_utente INT NOT NULL,
    tipo_prodotto VARCHAR(100) NOT NULL, -- es. 'Orecchie di Topolino personalizzate'
    altezza_cm INT NOT NULL,
    larghezza_cm INT NOT NULL,
    profondita_cm INT NOT NULL,
    materiale VARCHAR(100) NOT NULL, -- es. 'Classico Disney', 'Marvel Universe', 'Star Wars'
    note_cliente TEXT,
    prezzo_proposto DECIMAL(10,2) DEFAULT NULL, -- L'admin lo compilerà dopo aver valutato
    stato ENUM('In attesa', 'Preventivo inviato', 'Accettato', 'Rifiutato') DEFAULT 'In attesa',
    data_richiesta DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_utente) REFERENCES utenti(id) ON DELETE CASCADE
);

-- 7. Tabella Carrello Persistente (Per mantenere gli articoli tra le sessioni)
CREATE TABLE carrello_salvato (
    id_utente INT,
    id_prodotto INT,
    quantita INT NOT NULL,
    PRIMARY KEY (id_utente, id_prodotto),
    FOREIGN KEY (id_utente) REFERENCES utenti(id) ON DELETE CASCADE,
    FOREIGN KEY (id_prodotto) REFERENCES prodotti(id) ON DELETE CASCADE
);

-- ============================================================
--  DATI DI ESEMPIO
-- ============================================================

-- 1. Popoliamo la tabella UTENTI
INSERT INTO utenti (nome, cognome, email, password, ruolo) VALUES
('Admin', 'Wonder', 'admin@wondervault.it', 'admin123', 'admin'),
('Mickey', 'Mouse', 'mickey@disney.com', 'mickey123', 'cliente'),
('Paperino', 'Duck', 'paperino@disney.com', 'paperino123', 'cliente'),
('Minnie', 'Mouse', 'minnie@disney.com', 'minnie123', 'cliente');

-- 2. Popoliamo la tabella PRODOTTI (Il catalogo WonderVault)
INSERT INTO prodotti (nome, descrizione, prezzo, quantita_magazzino, immagine_url, categoria, franchise, badge) VALUES
('Felpa Notte Stellata', 'Felpa con cappuccio in cotone premium color lavanda notte, con stella dorata ricamata sul petto. Edizione WonderVault.', 45.00, 40, 'images/prodotti/felpa-notte-stellata.svg', 'Abbigliamento', 'Disney', 'Più amato'),
('Ciondolo Castello Incantato', 'Collana con ciondolo rotondo a forma di castello incantato, bordo dorato e smalto rosa lavanda.', 49.99, 30, 'images/prodotti/ciondolo-castello-incantato.svg', 'Accessori', 'Disney', 'Esclusiva'),
('Sfera delle Stelle', 'Sfera da collezione con cielo stellato e polvere di stelle dorata, appoggiata su una base dorata. Edizione limitata WonderVault.', 59.90, 25, 'images/prodotti/sfera-delle-stelle.svg', 'Collezionismo', 'Disney', 'Edizione limitata'),
('Tazza Cambiacolore', 'Tazza termica che cambia colore con le bevande calde, decorata con una stella magica dorata.', 16.50, 80, 'images/prodotti/tazza-cambiacolore.svg', 'Accessori', 'Disney', 'Novità'),
('Peluche Topolino Classico', 'Il morbidissimo peluche ufficiale di Topolino nel suo iconico vestito rosso. Altezza 35 cm.', 29.90, 50, 'images/prodotti/peluche-topolino.svg', 'Peluche', 'Disney', NULL),
('Orecchie Minnie Glitter', 'Cerchietto con orecchie e fiocco scintillante in edizione limitata WonderVault.', 25.00, 100, 'images/prodotti/orecchie-minnie.svg', 'Accessori', 'Disney', NULL),
('T-shirt Marvel Avengers', 'T-shirt ufficiale Marvel in cotone biologico con logo degli Avengers.', 24.90, 60, 'images/prodotti/tshirt-marvel.svg', 'Abbigliamento', 'Marvel', NULL),
('Spada Laser Luke Skywalker', 'Replica dettagliata della leggendaria spada laser di Star Wars, con effetti sonori e luminosi.', 199.00, 10, 'images/prodotti/spada-laser.svg', 'Collezionismo', 'Star Wars', NULL);

-- 3. Popoliamo alcuni ordini di prova per i test
INSERT INTO ordini (id_utente, totale, indirizzo, citta, cap, metodo_pagamento, stato) VALUES
(2, 61.50, 'Via dei Cartoni Animati 1', 'Roma', '00100', 'PayPal', 'Consegnato'),
(3, 139.79, 'Corso Disney 42', 'Milano', '20100', 'Carta di Credito / Debito', 'Spedito'),
(4, 70.00, 'Via delle Principesse 7', 'Torino', '10100', 'PayPal', 'In elaborazione');

INSERT INTO dettaglio_ordini (id_ordine, id_prodotto, quantita, prezzo_acquisto) VALUES
(1, 1, 1, 45.00),
(1, 4, 1, 16.50),
(2, 3, 1, 59.90),
(2, 2, 1, 49.99),
(2, 5, 1, 29.90),
(3, 1, 1, 45.00),
(3, 6, 1, 25.00);

-- 4. Inseriamo una richiesta su misura di prova
INSERT INTO richieste_su_misura (id_utente, tipo_prodotto, altezza_cm, larghezza_cm, profondita_cm, materiale, note_cliente, stato) VALUES
(4, 'Orecchie di Topolino personalizzate', 10, 24, 6, 'Classico Disney', 'Vorrei un paio di orecchie glitterate con il nome "Minnie" ricamato in argento.', 'In attesa');

-- 5. Inseriamo un carrello salvato di prova
INSERT INTO carrello_salvato (id_utente, id_prodotto, quantita) VALUES
(2, 4, 1);

-- ============================================================
--  VERIFICHE FINALI
-- ============================================================
SELECT * FROM utenti;
SELECT * FROM prodotti;
SELECT * FROM ordini;
SELECT * FROM dettaglio_ordini;
SELECT * FROM richieste_su_misura;
SELECT * FROM carrello_salvato;
