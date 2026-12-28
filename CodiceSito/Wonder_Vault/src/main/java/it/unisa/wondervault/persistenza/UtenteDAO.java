package it.unisa.wondervault.persistenza;

import it.unisa.wondervault.bean.Amministratore;
import it.unisa.wondervault.bean.Cliente;
import it.unisa.wondervault.bean.GestoreMagazzino;
import it.unisa.wondervault.bean.Utente;
import it.unisa.wondervault.bean.Ruolo;
import it.unisa.wondervault.web.DataSourceProvider;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/** Accesso alla tabella UTENTE. Solo PreparedStatement. */
public class UtenteDAO {

    /** Inserisce un nuovo utente (password già hashata). */
    public void salva(Utente u) throws PersistenzaException {
        String sql = "INSERT INTO UTENTE (nome, cognome, email, password_hash, ruolo) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DataSourceProvider.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getNome());
            ps.setString(2, u.getCognome());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getPasswordHash());
            ps.setString(5, u.getRuolo().name());
            if (ps.executeUpdate() == 0) {
                throw new PersistenzaException("Inserimento utente fallito: nessuna riga modificata");
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore salvataggio utente: " + e.getMessage(), e);
        }
    }

    /** Restituisce l'utente con l'email indicata, o null se non esiste. */
    public Utente trovaPerEmail(String email) throws PersistenzaException {
        String sql = "SELECT id_utente, nome, cognome, email, password_hash, ruolo FROM UTENTE WHERE email = ?";
        try (Connection conn = DataSourceProvider.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return map(rs);
                }
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore trovaPerEmail: " + e.getMessage(), e);
        }
        return null;
    }

    /** Restituisce l'utente con l'id indicato, o null se non esiste. */
    public Utente trovaPerId(int id) throws PersistenzaException {
        String sql = "SELECT id_utente, nome, cognome, email, password_hash, ruolo FROM UTENTE WHERE id_utente = ?";
        try (Connection conn = DataSourceProvider.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return map(rs);
                }
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore trovaPerId: " + e.getMessage(), e);
        }
        return null;
    }

    /** Aggiorna i dati di un utente esistente. */
    public void aggiorna(Utente u) throws PersistenzaException {
        String sql = "UPDATE UTENTE SET nome=?, cognome=?, email=?, password_hash=?, ruolo=? WHERE id_utente=?";
        try (Connection conn = DataSourceProvider.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getNome());
            ps.setString(2, u.getCognome());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getPasswordHash());
            ps.setString(5, u.getRuolo().name());
            ps.setInt(6, u.getId());
            if (ps.executeUpdate() == 0) {
                throw new PersistenzaException("Aggiornamento utente fallito: utente inesistente");
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore aggiornamento utente: " + e.getMessage(), e);
        }
    }

    private Utente map(ResultSet rs) throws SQLException {
        int id = rs.getInt("id_utente");
        String nome = rs.getString("nome");
        String cognome = rs.getString("cognome");
        String email = rs.getString("email");
        String passwordHash = rs.getString("password_hash");
        Ruolo ruolo = Ruolo.valueOf(rs.getString("ruolo"));
        switch (ruolo) {
            case CLIENTE:      return new Cliente(id, nome, cognome, email, passwordHash);
            case GESTORE_MAGAZZINO: return new GestoreMagazzino(id, nome, cognome, email, passwordHash);
            case AMMINISTRATORE: return new Amministratore(id, nome, cognome, email, passwordHash);
            default:           return new Utente(id, nome, cognome, email, passwordHash, ruolo) {};
        }
    }
}
