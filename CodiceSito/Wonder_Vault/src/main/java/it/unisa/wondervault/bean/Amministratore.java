package it.unisa.wondervault.bean;

/** Amministratore: super-utente, gestisce catalogo, inventario e spedizioni. */
public class Amministratore extends Utente {

    private static final long serialVersionUID = 1L;

    public Amministratore() {
        super();
    }

    public Amministratore(int id, String nome, String cognome, String email, String passwordHash) {
        super(id, nome, cognome, email, passwordHash, Ruolo.AMMINISTRATORE);
    }
}
