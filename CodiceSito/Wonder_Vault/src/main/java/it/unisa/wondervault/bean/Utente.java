package it.unisa.wondervault.bean;

import java.io.Serializable;

/**
 * Utente astratta. La gerarchia Utente -> Cliente / GestoreMagazzino / Amministratore
 * è mappata su un'unica tabella con colonna ruolo (SDD 3.4).
 */
public abstract class Utente implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String nome;
    private String cognome;
    private String email;
    private String passwordHash; // mai in chiaro
    private Ruolo ruolo;

    public Utente() {
    }

    public Utente(int id, String nome, String cognome, String email, String passwordHash, Ruolo ruolo) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.passwordHash = passwordHash;
        this.ruolo = ruolo;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCognome() { return cognome; }
    public void setCognome(String cognome) { this.cognome = cognome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public Ruolo getRuolo() { return ruolo; }
    public void setRuolo(Ruolo ruolo) { this.ruolo = ruolo; }

    /**
     * Confronta la password in chiaro con l'hash memorizzato (bcrypt).
     */
    public boolean verificaPassword(String password) {
        if (password == null || passwordHash == null) {
            return false;
        }
        return it.unisa.wondervault.security.BCrypt.checkpw(password, passwordHash);
    }

    @Override
    public String toString() {
        return "Utente[id=" + id + ", nome=" + nome + ", email=" + email + ", ruolo=" + ruolo + "]";
    }
}
