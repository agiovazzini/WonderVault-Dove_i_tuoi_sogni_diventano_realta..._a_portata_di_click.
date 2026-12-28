package it.unisa.wondervault.persistenza;

import it.unisa.wondervault.bean.Ordine;
import it.unisa.wondervault.bean.Pagamento;
import it.unisa.wondervault.bean.RigaOrdine;
import it.unisa.wondervault.bean.Spedizione;
import it.unisa.wondervault.bean.StatoOrdine;
import it.unisa.wondervault.web.DataSourceProvider;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/** Accesso a ORDINE, RIGA_ORDINE, PAGAMENTO, SPEDIZIONE. Solo PreparedStatement. */
public class OrdineDAO {

    /* ---------------- scrittura (dentro transazione aperta) ---------------- */

    /** Inserisce la testa dell'ordine e restituisce il numero generato. */
    public int salvaTesta(Ordine o, Connection conn) throws PersistenzaException {
        String sql = "INSERT INTO ORDINE (id_utente, data_ordine, stato, subtotale, sconto, costo_spedizione, totale, id_codice) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, new String[]{"numero"})) {
            ps.setInt(1, o.getIdUtente());
            ps.setObject(2, o.getDataOrdine());
            ps.setString(3, o.getStato().name());
            ps.setBigDecimal(4, o.getSubtotale());
            ps.setBigDecimal(5, o.getSconto());
            ps.setBigDecimal(6, o.getCostoSpedizione());
            ps.setBigDecimal(7, o.getTotale());
            if (o.getIdCodice() != null) ps.setInt(8, o.getIdCodice()); else ps.setNull(8, java.sql.Types.INTEGER);
            if (ps.executeUpdate() == 0) {
                throw new PersistenzaException("Inserimento ordine fallito");
            }
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore salvataggio testa ordine: " + e.getMessage(), e);
        }
        return -1;
    }

    public void salvaRighe(int numeroOrdine, List<RigaOrdine> righe, Connection conn) throws PersistenzaException {
        String sql = "INSERT INTO RIGA_ORDINE (numero, id_prodotto, quantita, prezzo_unitario) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (RigaOrdine r : righe) {
                ps.setInt(1, numeroOrdine);
                ps.setInt(2, r.getProdotto().getId());
                ps.setInt(3, r.getQuantita());
                ps.setBigDecimal(4, r.getPrezzoUnitario());
                ps.addBatch();
            }
            ps.executeBatch();
        } catch (SQLException e) {
            throw new PersistenzaException("Errore salvataggio righe ordine: " + e.getMessage(), e);
        }
    }

    public void salvaPagamento(Pagamento p, Connection conn) throws PersistenzaException {
        String sql = "INSERT INTO PAGAMENTO (numero, id_transazione, importo, metodo, data_pagamento) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.getNumeroOrdine());
            ps.setString(2, p.getIdTransazione());
            ps.setBigDecimal(3, p.getImporto());
            ps.setString(4, p.getMetodo());
            ps.setObject(5, p.getDataPagamento());
            if (ps.executeUpdate() == 0) {
                throw new PersistenzaException("Inserimento pagamento fallito");
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore salvataggio pagamento: " + e.getMessage(), e);
        }
    }

    public void salvaSpedizione(Spedizione s, Connection conn) throws PersistenzaException {
        String sql = "INSERT INTO SPEDIZIONE (numero, indirizzo, tracking_number) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, s.getNumeroOrdine());
            ps.setString(2, s.getIndirizzo());
            ps.setString(3, s.getTrackingNumber());
            if (ps.executeUpdate() == 0) {
                throw new PersistenzaException("Inserimento spedizione fallito");
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore salvataggio spedizione: " + e.getMessage(), e);
        }
    }

    /* ---------------- lettura ---------------- */

    public Ordine trovaPerNumero(int numero) throws PersistenzaException {
        String sql = "SELECT * FROM ORDINE WHERE numero=?";
        try (Connection conn = DataSourceProvider.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, numero);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Ordine o = mapTesta(rs);
                    o.setRighe(caricaRighe(numero, conn));
                    o.setPagamento(caricaPagamento(numero, conn));
                    o.setSpedizione(caricaSpedizione(numero, conn));
                    return o;
                }
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore trovaPerNumero: " + e.getMessage(), e);
        }
        return null;
    }

    public List<Ordine> trovaPerCliente(int idUtente) throws PersistenzaException {
        String sql = "SELECT * FROM ORDINE WHERE id_utente=? ORDER BY data_ordine DESC, numero DESC";
        List<Ordine> lista = new ArrayList<>();
        try (Connection conn = DataSourceProvider.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUtente);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Ordine o = mapTesta(rs);
                    int numero = o.getNumero();
                    o.setRighe(caricaRighe(numero, conn));
                    o.setPagamento(caricaPagamento(numero, conn));
                    o.setSpedizione(caricaSpedizione(numero, conn));
                    lista.add(o);
                }
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore trovaPerCliente: " + e.getMessage(), e);
        }
        return lista;
    }

    /** Ordini in lavorazione, dal più vecchio (per da evadere). */
    public List<Ordine> trovaPerStato(StatoOrdine stato) throws PersistenzaException {
        String sql = "SELECT * FROM ORDINE WHERE stato=? ORDER BY data_ordine ASC, numero ASC";
        List<Ordine> lista = new ArrayList<>();
        try (Connection conn = DataSourceProvider.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, stato.name());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Ordine o = mapTesta(rs);
                    int numero = o.getNumero();
                    o.setRighe(caricaRighe(numero, conn));
                    o.setPagamento(caricaPagamento(numero, conn));
                    o.setSpedizione(caricaSpedizione(numero, conn));
                    lista.add(o);
                }
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore trovaPerStato: " + e.getMessage(), e);
        }
        return lista;
    }

    /** Passa l'ordine a SPEDITO e registra il tracking number. */
    public void aggiornaStatoSpedito(int numero, String trackingNumber, Connection conn) throws PersistenzaException {
        String sqlOrdine = "UPDATE ORDINE SET stato='SPEDITO' WHERE numero=? AND stato='IN_LAVORAZIONE'";
        try (PreparedStatement ps = conn.prepareStatement(sqlOrdine)) {
            ps.setInt(1, numero);
            int righe = ps.executeUpdate();
            if (righe == 0) {
                throw new PersistenzaException("Ordine non trovato o già spedito");
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore aggiornamento stato ordine: " + e.getMessage(), e);
        }
        String sqlSped = "UPDATE SPEDIZIONE SET tracking_number=? WHERE numero=?";
        try (PreparedStatement ps = conn.prepareStatement(sqlSped)) {
            ps.setString(1, trackingNumber);
            ps.setInt(2, numero);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenzaException("Errore aggiornamento tracking: " + e.getMessage(), e);
        }
    }

    /* ---------------- mapping ---------------- */

    private Ordine mapTesta(ResultSet rs) throws SQLException {
        Ordine o = new Ordine();
        o.setNumero(rs.getInt("numero"));
        o.setIdUtente(rs.getInt("id_utente"));
        o.setDataOrdine(rs.getTimestamp("data_ordine").toLocalDateTime());
        o.setStato(StatoOrdine.valueOf(rs.getString("stato")));
        o.setSubtotale(rs.getBigDecimal("subtotale"));
        o.setSconto(rs.getBigDecimal("sconto"));
        o.setCostoSpedizione(rs.getBigDecimal("costo_spedizione"));
        o.setTotale(rs.getBigDecimal("totale"));
        if (rs.getObject("id_codice") != null) o.setIdCodice(rs.getInt("id_codice"));
        return o;
    }

    private List<RigaOrdine> caricaRighe(int numero, Connection conn) throws SQLException {
        List<RigaOrdine> lista = new ArrayList<>();
        String sql = "SELECT r.id_prodotto, r.quantita, r.prezzo_unitario, p.sku, p.titolo "
                + "FROM RIGA_ORDINE r JOIN PRODOTTO p ON r.id_prodotto=p.id_prodotto WHERE r.numero=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, numero);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ProdottoBean prod = new ProdottoBean();
                    prod.setId(rs.getInt("id_prodotto"));
                    prod.setSku(rs.getString("sku"));
                    prod.setTitolo(rs.getString("titolo"));
                    RigaOrdine r = new RigaOrdine();
                    r.setProdotto(prod);
                    r.setQuantita(rs.getInt("quantita"));
                    r.setPrezzoUnitario(rs.getBigDecimal("prezzo_unitario"));
                    lista.add(r);
                }
            }
        }
        return lista;
    }

    private Pagamento caricaPagamento(int numero, Connection conn) throws SQLException {
        String sql = "SELECT * FROM PAGAMENTO WHERE numero=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, numero);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Pagamento p = new Pagamento();
                    p.setNumeroOrdine(rs.getInt("numero"));
                    p.setIdTransazione(rs.getString("id_transazione"));
                    p.setImporto(rs.getBigDecimal("importo"));
                    p.setMetodo(rs.getString("metodo"));
                    p.setDataPagamento(rs.getTimestamp("data_pagamento").toLocalDateTime());
                    return p;
                }
            }
        }
        return null;
    }

    private Spedizione caricaSpedizione(int numero, Connection conn) throws SQLException {
        String sql = "SELECT * FROM SPEDIZIONE WHERE numero=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, numero);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Spedizione s = new Spedizione();
                    s.setNumeroOrdine(rs.getInt("numero"));
                    s.setIndirizzo(rs.getString("indirizzo"));
                    s.setTrackingNumber(rs.getString("tracking_number"));
                    return s;
                }
            }
        }
        return null;
    }

    /* bean leggero per le righe (evita di caricare giacenza/immagini nello storico) */
    public static class ProdottoBean extends it.unisa.wondervault.bean.Prodotto {
        private static final long serialVersionUID = 1L;
    }
}
