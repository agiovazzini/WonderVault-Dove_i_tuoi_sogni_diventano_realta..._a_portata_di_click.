package it.unisa.wondervault.persistenza;

import it.unisa.wondervault.bean.Indirizzo;
import it.unisa.wondervault.web.DataSourceProvider;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** Accesso alla tabella INDIRIZZO. Solo PreparedStatement. */
public class IndirizzoDAO {

    /** Inserisce un nuovo indirizzo e restituisce l'oggetto con id assegnato. */
    public Indirizzo salva(Indirizzo indirizzo) throws PersistenzaException {
        String sql = "INSERT INTO INDIRIZZO (id_utente, destinatario, via, civico, cap, citta, provincia, nazione) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DataSourceProvider.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, new String[]{"id_indirizzo"})) {
            ps.setInt(1, indirizzo.getIdUtente());
            ps.setString(2, indirizzo.getDestinatario());
            ps.setString(3, indirizzo.getVia());
            ps.setString(4, indirizzo.getCivico());
            ps.setString(5, indirizzo.getCap());
            ps.setString(6, indirizzo.getCitta());
            ps.setString(7, indirizzo.getProvincia());
            ps.setString(8, indirizzo.getNazione());
            if (ps.executeUpdate() == 0) {
                throw new PersistenzaException("Inserimento indirizzo fallito");
            }
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    indirizzo.setId(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore salvataggio indirizzo: " + e.getMessage(), e);
        }
        return indirizzo;
    }

    /** Restituisce l'indirizzo con l'id indicato, o null. */
    public Indirizzo trovaPerId(int id) throws PersistenzaException {
        String sql = "SELECT * FROM INDIRIZZO WHERE id_indirizzo = ?";
        try (Connection conn = DataSourceProvider.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore trovaPerId indirizzo: " + e.getMessage(), e);
        }
        return null;
    }

    /** Restituisce tutti gli indirizzi di un cliente. */
    public List<Indirizzo> trovaPerCliente(int idUtente) throws PersistenzaException {
        String sql = "SELECT * FROM INDIRIZZO WHERE id_utente = ? ORDER BY id_indirizzo";
        List<Indirizzo> lista = new ArrayList<>();
        try (Connection conn = DataSourceProvider.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUtente);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(map(rs));
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore trovaPerCliente indirizzo: " + e.getMessage(), e);
        }
        return lista;
    }

    /** Aggiorna un indirizzo esistente (verifica appartenenza altrove). */
    public void aggiorna(Indirizzo indirizzo) throws PersistenzaException {
        String sql = "UPDATE INDIRIZZO SET destinatario=?, via=?, civico=?, cap=?, citta=?, provincia=?, nazione=? "
                + "WHERE id_indirizzo=? AND id_utente=?";
        try (Connection conn = DataSourceProvider.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, indirizzo.getDestinatario());
            ps.setString(2, indirizzo.getVia());
            ps.setString(3, indirizzo.getCivico());
            ps.setString(4, indirizzo.getCap());
            ps.setString(5, indirizzo.getCitta());
            ps.setString(6, indirizzo.getProvincia());
            ps.setString(7, indirizzo.getNazione());
            ps.setInt(8, indirizzo.getId());
            ps.setInt(9, indirizzo.getIdUtente());
            if (ps.executeUpdate() == 0) {
                throw new PersistenzaException("Indirizzo non trovato o non appartenente al cliente");
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore aggiornamento indirizzo: " + e.getMessage(), e);
        }
    }

    private Indirizzo map(ResultSet rs) throws SQLException {
        Indirizzo i = new Indirizzo();
        i.setId(rs.getInt("id_indirizzo"));
        i.setIdUtente(rs.getInt("id_utente"));
        i.setDestinatario(rs.getString("destinatario"));
        i.setVia(rs.getString("via"));
        i.setCivico(rs.getString("civico"));
        i.setCap(rs.getString("cap"));
        i.setCitta(rs.getString("citta"));
        i.setProvincia(rs.getString("provincia"));
        i.setNazione(rs.getString("nazione"));
        return i;
    }
}
