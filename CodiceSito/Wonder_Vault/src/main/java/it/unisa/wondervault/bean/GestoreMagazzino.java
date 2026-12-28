package it.unisa.wondervault.bean;

/** Gestore Magazzino: aggiorna scorte e stato spedizione ordini. */
public class GestoreMagazzino extends Utente {

    private static final long serialVersionUID = 1L;

    public GestoreMagazzino() {
        super();
    }

    public GestoreMagazzino(int id, String nome, String cognome, String email, String passwordHash) {
        super(id, nome, cognome, email, passwordHash, Ruolo.GESTORE_MAGAZZINO);
    }
}
