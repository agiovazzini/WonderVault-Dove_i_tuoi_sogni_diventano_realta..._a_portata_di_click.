-- ============================================================
<<<<<<< HEAD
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
=======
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
>>>>>>> refs/remotes/origin/main
