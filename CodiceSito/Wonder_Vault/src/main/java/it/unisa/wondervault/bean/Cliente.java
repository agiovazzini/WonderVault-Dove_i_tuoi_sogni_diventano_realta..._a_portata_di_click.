package it.unisa.wondervault.bean;

/** Cliente: utente che acquista, gestisce indirizzi e consulta lo storico ordini. */
public class Cliente extends Utente {

    private static final long serialVersionUID = 1L;

    public Cliente() {
        super();
    }

    public Cliente(int id, String nome, String cognome, String email, String passwordHash) {
        super(id, nome, cognome, email, passwordHash, Ruolo.CLIENTE);
    }
}
