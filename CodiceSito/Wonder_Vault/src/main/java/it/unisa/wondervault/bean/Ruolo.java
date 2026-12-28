package it.unisa.wondervault.bean;

/**
 * Ruoli di sistema (SDD 3.4 / ODD 3.2).
 * L'Amministratore è super-utente: può svolgere anche le funzioni del Gestore Magazzino.
 */
public enum Ruolo {
    CLIENTE,
    GESTORE_MAGAZZINO,
    AMMINISTRATORE
}
