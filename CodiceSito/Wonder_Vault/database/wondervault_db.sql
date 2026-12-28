-- ============================================================
--  WONDERVAULT - Database MySQL (schema normalizzato per SDD 3.4 / ODD v1.0)
--  E-commerce ufficiale di prodotti di collezionismo
--  Mantiene le tabelle richieste_su_misura e carrello_salvato
--  per preservare le funzioni esistenti (RichiestaPreventivo, /invia-richiesta).
-- ============================================================

-- 1. Creazione del database
DROP SCHEMA IF EXISTS wondervault_db;
CREATE DATABASE IF NOT EXISTS wondervault_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE wondervault_db;

-- ------------------------------------------------------------------
-- 2. UTENTE (id, nome, cognome, email, password_hash, ruolo)
--  Ruolo ∈ {CLIENTE, GESTORE_MAGAZZINO, AMMINISTRATORE}
--  password_hash: solo hash bcrypt, mai password in chiaro
-- ------------------------------------------------------------------
CREATE TABLE UTENTE (
    id_utente       INT AUTO_INCREMENT PRIMARY KEY,
    nome            VARCHAR(50)   NOT NULL,
    cognome         VARCHAR(50)   NOT NULL,
    email           VARCHAR(100)  UNIQUE NOT NULL,
    password_hash   VARCHAR(255)  NOT NULL,
    ruolo           ENUM('CLIENTE','GESTORE_MAGAZZINO','AMMINISTRATORE') NOT NULL DEFAULT 'CLIENTE',
    data_registrazione DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- ------------------------------------------------------------------
-- 3. INDIRIZZO (rubrica spedizioni del Cliente)
-- ------------------------------------------------------------------
CREATE TABLE INDIRIZZO (
    id_indirizzo   INT AUTO_INCREMENT PRIMARY KEY,
    id_utente      INT NOT NULL,
    destinatario   VARCHAR(100) NOT NULL,
    via            VARCHAR(100) NOT NULL,
    civico         VARCHAR(10)  NOT NULL,
    cap            CHAR(5)      NOT NULL,
    citta          VARCHAR(60)  NOT NULL,
    provincia      CHAR(2)      NOT NULL,
    nazione        VARCHAR(60)  NOT NULL,
    FOREIGN KEY (id_utente) REFERENCES UTENTE(id_utente) ON DELETE CASCADE
) ENGINE=InnoDB;

-- ------------------------------------------------------------------
-- 4. CATEGORIA e FRANCHISE
-- ------------------------------------------------------------------
CREATE TABLE CATEGORIA (
    id_categoria INT AUTO_INCREMENT PRIMARY KEY,
    nome         VARCHAR(100) NOT NULL UNIQUE
) ENGINE=InnoDB;

CREATE TABLE FRANCHISE (
    id_franchise INT AUTO_INCREMENT PRIMARY KEY,
    nome         VARCHAR(100) NOT NULL UNIQUE
) ENGINE=InnoDB;

-- ------------------------------------------------------------------
-- 5. PRODOTTO (sku, titolo, descrizione, prezzo, attivo, data_inserimento, categoria, franchise)
-- ------------------------------------------------------------------
CREATE TABLE PRODOTTO (
    id_prodotto     INT AUTO_INCREMENT PRIMARY KEY,
    sku             VARCHAR(20)  NOT NULL UNIQUE,
    titolo          VARCHAR(100) NOT NULL,
    descrizione     VARCHAR(2000),
    prezzo          DECIMAL(10,2) NOT NULL,
    attivo          BOOLEAN      NOT NULL DEFAULT TRUE,
    data_inserimento DATETIME    DEFAULT CURRENT_TIMESTAMP,
    id_categoria    INT NOT NULL,
    id_franchise    INT,
    FOREIGN KEY (id_categoria) REFERENCES CATEGORIA(id_categoria),
    FOREIGN KEY (id_franchise) REFERENCES FRANCHISE(id_franchise)
) ENGINE=InnoDB;

-- ------------------------------------------------------------------
-- 6. IMMAGINE_PRODOTTO (1..N per prodotto, esattamente una principale)
-- ------------------------------------------------------------------
CREATE TABLE IMMAGINE_PRODOTTO (
    id_immagine  INT AUTO_INCREMENT PRIMARY KEY,
    id_prodotto  INT NOT NULL,
    url          VARCHAR(255) NOT NULL,
    principale   BOOLEAN NOT NULL DEFAULT FALSE,
    FOREIGN KEY (id_prodotto) REFERENCES PRODOTTO(id_prodotto) ON DELETE CASCADE
) ENGINE=InnoDB;

-- ------------------------------------------------------------------
-- 7. GIACENZA (1:1 con PRODOTTO, con colonna versione per concorrenza ottimistica UC-13)
-- ------------------------------------------------------------------
CREATE TABLE GIACENZA (
    id_prodotto        INT PRIMARY KEY,
    quantita_disponibile INT NOT NULL DEFAULT 0,
    versione           INT NOT NULL DEFAULT 0,
    FOREIGN KEY (id_prodotto) REFERENCES PRODOTTO(id_prodotto) ON DELETE CASCADE
) ENGINE=InnoDB;

-- ------------------------------------------------------------------
-- 8. CODICE_SCONTO (codice univoco, tipo PERCENTUALE/FISSO, scadenza, attivo)
-- ------------------------------------------------------------------
CREATE TABLE CODICE_SCONTO (
    id_codice    INT AUTO_INCREMENT PRIMARY KEY,
    codice       VARCHAR(20) NOT NULL UNIQUE,
    tipo         ENUM('PERCENTUALE','FISSO') NOT NULL,
    valore       DECIMAL(10,2) NOT NULL,
    data_scadenza DATE NOT NULL,
    attivo       BOOLEAN NOT NULL DEFAULT TRUE
) ENGINE=InnoDB;

-- ------------------------------------------------------------------
-- 9. ORDINE (numero auto-increment, stato IN_LAVORAZIONE/SPEDITO, importi DECIMAL(10,2))
-- ------------------------------------------------------------------
CREATE TABLE ORDINE (
    numero           INT AUTO_INCREMENT PRIMARY KEY,
    id_utente        INT NOT NULL,
    data_ordine      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    stato            ENUM('IN_LAVORAZIONE','SPEDITO') NOT NULL DEFAULT 'IN_LAVORAZIONE',
    subtotale        DECIMAL(10,2) NOT NULL DEFAULT 0,
    sconto           DECIMAL(10,2) NOT NULL DEFAULT 0,
    costo_spedizione DECIMAL(10,2) NOT NULL DEFAULT 0,
    totale           DECIMAL(10,2) NOT NULL DEFAULT 0,
    id_codice        INT,
    FOREIGN KEY (id_utente) REFERENCES UTENTE(id_utente),
    FOREIGN KEY (id_codice) REFERENCES CODICE_SCONTO(id_codice)
) ENGINE=InnoDB;

-- ------------------------------------------------------------------
-- 10. RIGA_ORDINE (composizione 1:N con ORDINE, prezzo_unitario congelato)
-- ------------------------------------------------------------------
CREATE TABLE RIGA_ORDINE (
    numero        INT NOT NULL,
    id_prodotto   INT NOT NULL,
    quantita      INT NOT NULL,
    prezzo_unitario DECIMAL(10,2) NOT NULL,
    PRIMARY KEY (numero, id_prodotto),
    FOREIGN KEY (numero) REFERENCES ORDINE(numero) ON DELETE CASCADE,
    FOREIGN KEY (id_prodotto) REFERENCES PRODOTTO(id_prodotto)
) ENGINE=InnoDB;

-- ------------------------------------------------------------------
-- 11. PAGAMENTO (1:1 con ORDINE, solo pagamenti autorizzati)
-- ------------------------------------------------------------------
CREATE TABLE PAGAMENTO (
    numero         INT PRIMARY KEY,
    id_transazione VARCHAR(100) NOT NULL,
    importo        DECIMAL(10,2) NOT NULL,
    metodo         VARCHAR(50) NOT NULL,
    data_pagamento DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (numero) REFERENCES ORDINE(numero) ON DELETE CASCADE
) ENGINE=InnoDB;

-- ------------------------------------------------------------------
-- 12. SPEDIZIONE (1:1 con ORDINE, tracking_number valorizzato se SPEDITO)
-- ------------------------------------------------------------------
CREATE TABLE SPEDIZIONE (
    numero          INT PRIMARY KEY,
    indirizzo       VARCHAR(255) NOT NULL,
    tracking_number VARCHAR(30),
    FOREIGN KEY (numero) REFERENCES ORDINE(numero) ON DELETE CASCADE
) ENGINE=InnoDB;

-- ------------------------------------------------------------------
-- 13. Tabella esistente preservata (carrello persistente)
-- ------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS carrello_salvato (
    id_utente INT,
    id_prodotto INT,
    quantita INT NOT NULL,
    PRIMARY KEY (id_utente, id_prodotto),
    FOREIGN KEY (id_utente) REFERENCES UTENTE(id_utente) ON DELETE CASCADE,
    FOREIGN KEY (id_prodotto) REFERENCES PRODOTTO(id_prodotto) ON DELETE CASCADE
) ENGINE=InnoDB;

-- ============================================================
--  DATI SEED (TCS sezione 2)
-- ============================================================

-- Categorie
INSERT INTO CATEGORIA (nome) VALUES
('Abbigliamento'), ('Collezionismo'), ('Accessori'), ('Peluche'), ('Home Decor');

-- Franchise
INSERT INTO FRANCHISE (nome) VALUES
('Disney'), ('Marvel'), ('Star Wars'), ('Pixar');

-- Utenti (password hash bcrypt)
INSERT INTO UTENTE (nome, cognome, email, password_hash, ruolo) VALUES
('Mario',  'Rossi',  'mario.rossi@example.com',  '$2a$10$LobhM1GVkTDs3hZITcAfcAUaosv0N6hPfsnGdpbZqHv1GCKWvbXdw', 'CLIENTE'),
('Anna',   'Verdi',  'anna.verdi@example.com',   '$2a$10$LobhM1GVkTDs3hZITcAfcAUaosv0N6hPfsnGdpbZqHv1GCKWvbXdw', 'CLIENTE'),
('Gestore','Magazzino','magazzino@wondervault.it','$2a$10$Gg4lixzQZGfU6KIsjYnbVwCi7vjpaIRIFWXuZBasmTSsJbzJ1PNf0', 'GESTORE_MAGAZZINO'),
('Admin',  'Wonder', 'admin@wondervault.it',   '$2a$10$CDIFS/X3KuWxi3zcMZPpNQavI9fr6iaww6G1Nw7UniiLGVxzBwoPY', 'AMMINISTRATORE');

-- Indirizzo di Mario Rossi a Salerno (per checkout UC-9) e indirizzo di Anna Verdi
INSERT INTO INDIRIZZO (id_utente, destinatario, via, civico, cap, citta, provincia, nazione) VALUES
(1, 'Mario Rossi', 'Via Roma', '10', '84084', 'Fisciano', 'SA', 'Italia'),
(2, 'Anna Verdi',  'Via Verdi', '1', '84100', 'Salerno', 'SA', 'Italia');

-- Prodotti (SKU, titolo, descrizione, prezzo, attivo, categoria, franchise)
INSERT INTO PRODOTTO (sku, titolo, descrizione, prezzo, attivo, id_categoria, id_franchise) VALUES
('SW-VAD-001', 'Statuetta Darth Vader Collector Edition', 'Statuetta da collezione di Darth Vader, edizione da collezione.', 79.90, TRUE,  2, 3),
('MV-TSH-001', 'Maglietta Marvel', 'T-shirt ufficiale Marvel in cotone biologico con logo degli Avengers.', 20.00, TRUE,  1, 2),
('DS-PEL-001', 'Peluche Disney', 'Peluche ufficiale Disney, morbido e adorabile.', 20.00, TRUE,  4, 1),
('PX-KEY-001', 'Portachiavi Pixar', 'Portachiavi ispirato ai personaggi Pixar.', 10.00, TRUE,  3, 4),
('MV-TAZ-001', 'Tazza Iron Man', 'Tazza termica che cambia colore con le bevande calde.', 12.50, TRUE,  3, 2),
('DS-OLD-001', 'Poster Disney Vintage', 'Poster vintage di Disney, pezzo da collezione.', 15.00, FALSE, 5, 1);

-- Immagini (una principale per prodotto)
INSERT INTO IMMAGINE_PRODOTTO (id_prodotto, url, principale) VALUES
(1, 'images/prodotti/spada-laser.svg', TRUE),
(2, 'images/prodotti/tshirt-marvel.svg', TRUE),
(3, 'images/prodotti/peluche-topolino.svg', TRUE),
(4, 'images/prodotti/orecchie-minnie.svg', TRUE),
(5, 'images/prodotti/tazza-cambiacolore.svg', TRUE),
(6, 'images/default.png', TRUE);

-- Giacenze (quantità iniziali TCS)
INSERT INTO GIACENZA (id_prodotto, quantita_disponibile, versione) VALUES
(1, 5, 0),   -- SW-VAD-001
(2, 20, 0),  -- MV-TSH-001
(3, 10, 0),  -- DS-PEL-001
(4, 50, 0),  -- PX-KEY-001
(5, 0, 0),   -- MV-TAZ-001 (esaurito)
(6, 3, 0);   -- DS-OLD-001 (disattivato)

-- Codici sconto (TCS)
INSERT INTO CODICE_SCONTO (codice, tipo, valore, data_scadenza, attivo) VALUES
('SCONTO10', 'PERCENTUALE', 10.00, '2027-12-31', TRUE),
('MENO5',    'FISSO',       5.00,  '2027-12-31', TRUE),
('MAXI100',  'FISSO',      100.00, '2027-12-31', TRUE),
('OGGI10',   'PERCENTUALE', 10.00, '2026-12-28', TRUE),
('OGGI5',    'FISSO',        5.00, '2026-12-28', TRUE),
('SCADUTO20','PERCENTUALE', 20.00, '2026-01-01', TRUE),
('SPENTO15', 'PERCENTUALE', 15.00, '2027-12-31', FALSE);

-- Ordini 1001 e 1002 di Mario Rossi
INSERT INTO ORDINE (id_utente, data_ordine, stato, subtotale, sconto, costo_spedizione, totale, id_codice) VALUES
(1, '2026-11-10 10:00:00', 'IN_LAVORAZIONE', 79.90, 0.00, 0.00, 79.90, NULL),
(1, '2026-11-20 10:00:00', 'SPEDITO',        20.00, 0.00, 5.90, 25.90, NULL);

INSERT INTO RIGA_ORDINE (numero, id_prodotto, quantita, prezzo_unitario) VALUES
(1001, 1, 1, 79.90),
(1002, 2, 1, 20.00);

INSERT INTO PAGAMENTO (numero, id_transazione, importo, metodo) VALUES
(1001, 'TXN-1001-001', 79.90, 'CARTA_DI_CREDITO'),
(1002, 'TXN-1002-001', 25.90, 'CARTA_DI_CREDITO');

INSERT INTO SPEDIZIONE (numero, indirizzo, tracking_number) VALUES
(1001, 'Via Roma, 10 - 84084 Fisciano SA - Italia', NULL),
(1002, 'Via Roma, 10 - 84084 Fisciano SA - Italia', 'IT1234567890');

-- ============================================================
--  Tabelle legacy preservate per compatibilità con le funzioni
--  esistenti (RichiestaPreventivo, RichiestaSuMisura, carrello salvato)
--  Mantenute vuote: il nuovo codice usa le tabelle normalizzate sopra.
-- ============================================================
CREATE TABLE IF NOT EXISTS utenti (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    cognome VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    ruolo ENUM('admin','cliente') DEFAULT 'cliente',
    data_registrazione DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS prodotti (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descrizione TEXT,
    prezzo DECIMAL(10,2) NOT NULL,
    quantita_magazzino INT DEFAULT 0,
    immagine_url VARCHAR(255),
    categoria VARCHAR(50),
    franchise VARCHAR(50) NOT NULL DEFAULT 'Disney',
    badge VARCHAR(50) DEFAULT NULL,
    eliminato BOOLEAN DEFAULT FALSE
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS ordini (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_utente INT NOT NULL,
    data_ordine DATETIME DEFAULT CURRENT_TIMESTAMP,
    totale DECIMAL(10,2) NOT NULL,
    indirizzo VARCHAR(255) NOT NULL,
    citta VARCHAR(100) NOT NULL,
    cap VARCHAR(10) NOT NULL,
    metodo_pagamento VARCHAR(50) NOT NULL,
    stato ENUM('In elaborazione','Spedito','Consegnato','Annullato') DEFAULT 'In elaborazione',
    FOREIGN KEY (id_utente) REFERENCES utenti(id) ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS dettaglio_ordini (
    id_ordine INT NOT NULL,
    id_prodotto INT NOT NULL,
    quantita INT NOT NULL,
    prezzo_acquisto DECIMAL(10,2) NOT NULL,
    PRIMARY KEY (id_ordine, id_prodotto),
    FOREIGN KEY (id_ordine) REFERENCES ordini(id) ON DELETE CASCADE,
    FOREIGN KEY (id_prodotto) REFERENCES prodotti(id)
) ENGINE=InnoDB;

-- ============================================================
--  VERIFICHE FINALI
-- ============================================================
SELECT 'UTENTE' AS tabella, COUNT(*) AS righe FROM UTENTE
UNION ALL SELECT 'PRODOTTO', COUNT(*) FROM PRODOTTO
UNION ALL SELECT 'ORDINE', COUNT(*) FROM ORDINE
UNION ALL SELECT 'CODICE_SCONTO', COUNT(*) FROM CODICE_SCONTO
UNION ALL SELECT 'GIACENZA', COUNT(*) FROM GIACENZA;
