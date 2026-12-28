package it.unisa.wondervault.persistenza;

import it.unisa.wondervault.bean.Giacenza;
import it.unisa.wondervault.web.DataSourceProvider;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Map;

/** Accesso a GIACENZA: lettura, blocco pessimistico (FOR UPDATE), aggiornamento con versione, decremento. */
public class GiacenzaDAO {

    /** Restituisce quantità disponibile e versione del prodotto. */
    public Giacenza leggi(int idProdotto, Connection conn) throws PersistenzaException {
        String sql = "SELECT id_prodotto, quantita_disponibile, versione FROM GIACENZA WHERE id_prodotto=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idProdotto);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Giacenza g = new Giacenza();
                    g.setIdProdotto(rs.getInt("id_prodotto"));
                    g.setQuantitaDisp(rs.getInt("quantita_disponibile"));
                    g.setVersione(rs.getInt("versione"));
                    return g;
                }
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore leggi giacenza: " + e.getMessage(), e);
        }
        return null;
    }

    /** Crea la giacenza iniziale (chiamato dentro transazione). */
    public void crea(int idProdotto, int quantita, Connection conn) throws PersistenzaException {
        String sql = "INSERT INTO GIACENZA (id_prodotto, quantita_disponibile, versione) VALUES (?, ?, 0)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idProdotto);
            ps.setInt(2, quantita);
            if (ps.executeUpdate() == 0) {
                throw new PersistenzaException("Creazione giacenza fallita");
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore creazione giacenza: " + e.getMessage(), e);
        }
    }

    /** Blocca le righe (SELECT ... FOR UPDATE) - il blocco avviene a livello di lettura singola. */
    public Giacenza blocca(int idProdotto, Connection conn) throws PersistenzaException {
        String sql = "SELECT id_prodotto, quantita_disponibile, versione FROM GIACENZA WHERE id_prodotto=? FOR UPDATE";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idProdotto);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Giacenza g = new Giacenza();
                    g.setIdProdotto(rs.getInt("id_prodotto"));
                    g.setQuantitaDisp(rs.getInt("quantita_disponibile"));
                    g.setVersione(rs.getInt("versione"));
                    return g;
                }
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore blocco giacenza: " + e.getMessage(), e);
        }
        return null;
    }

    /** Imposta la quantità assoluta se la versione coincide (UC-13). Incrementa la versione. */
    public boolean aggiornaSeVersione(String sku, int nuovaQuantita, int versioneAttesa, Connection conn,
                                      ProdottoDAO prodottoDAO) throws PersistenzaException {
        // recupera id_prodotto dallo sku
        String sqlSku = "SELECT id_prodotto FROM PRODOTTO WHERE sku=?";
        Integer idProdotto = null;
        try (PreparedStatement ps = conn.prepareStatement(sqlSku)) {
            ps.setString(1, sku);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) idProdotto = rs.getInt("id_prodotto");
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore lookup sku: " + e.getMessage(), e);
        }
        if (idProdotto == null) return false;

        String sql = "UPDATE GIACENZA SET quantita_disponibile=?, versione=versione+1 "
                + "WHERE id_prodotto=? AND versione=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nuovaQuantita);
            ps.setInt(2, idProdotto);
            ps.setInt(3, versioneAttesa);
            int righe = ps.executeUpdate();
            if (righe == 0) {
                // conflitto di versione
                Giacenza attuale = leggi(idProdotto, conn);
                throw new it.unisa.wondervault.eccezioni.WonderVaultException.ConflittoVersioneException(
                    "Giacenza modificata da un altro operatore. Versione attuale: "
                    + (attuale != null ? attuale.getVersione() : "sconosciuta"));
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore aggiornamento scorte: " + e.getMessage(), e);
        }
        return true;
    }

    /** Decrementa le quantità (chiamato dopo autorizzazione pagamento, stessa transazione). */
    public void decrementa(Map<Integer, Integer> righe, Connection conn) throws PersistenzaException {
        // aggiorna in ordine di id prodotto per evitare deadlock
        righe.keySet().stream().sorted().forEach(idProdotto -> {
            String sql = "UPDATE GIACENZA SET quantita_disponibile = quantita_disponibile - ?, versione = versione + 1 "
                    + "WHERE id_prodotto=? AND quantita_disponibile >= ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                int qta = righe.get(idProdotto);
                ps.setInt(1, qta);
                ps.setInt(2, idProdotto);
                ps.setInt(3, qta);
                if (ps.executeUpdate() != 1) {
                    throw new PersistenzaException("Stock insufficiente per prodotto id=" + idProdotto);
                }
            } catch (SQLException e) {
                throw new PersistenzaException("Errore decremento giacenza: " + e.getMessage(), e);
            }
        });
    }
}
