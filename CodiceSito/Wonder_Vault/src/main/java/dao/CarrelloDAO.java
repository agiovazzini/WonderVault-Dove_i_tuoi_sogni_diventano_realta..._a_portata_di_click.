package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.naming.*;
import javax.sql.DataSource;
import model.Carrello;
import model.ItemCarrello;
import model.Prodotto;

public class CarrelloDAO {

    private Connection getConnection() throws SQLException {
        try {
            Context initCtx = new InitialContext();
            Context envCtx = (Context) initCtx.lookup("java:comp/env");
            return ((DataSource) envCtx.lookup("jdbc/wondervault_db")).getConnection();
        } catch (NamingException e) {
            throw new SQLException("Errore JNDI", e);
        }
    }

    // SALVA IL CARRELLO (svuota il vecchio e inserisce il nuovo)
    public void salvaCarrello(int idUtente, Carrello carrello) throws SQLException {
        String delete = "DELETE FROM carrello_salvato WHERE id_utente = ?";
        String insert = "INSERT INTO carrello_salvato (id_utente, id_prodotto, quantita) VALUES (?, ?, ?)";

        try (Connection conn = getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement psDel = conn.prepareStatement(delete);
                 PreparedStatement psIns = conn.prepareStatement(insert)) {
                
                psDel.setInt(1, idUtente);
                psDel.executeUpdate();
                
                for (ItemCarrello item : carrello.getItems()) {
                    psIns.setInt(1, idUtente);
                    psIns.setInt(2, item.getProdotto().getId());
                    psIns.setInt(3, item.getQuantita());
                    psIns.executeUpdate();
                }
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    // CARICA IL CARRELLO (ricostruisce l'oggetto rispettando la disponibilità)
    public Carrello caricaCarrello(int idUtente) throws SQLException {
        Carrello carrello = new Carrello();
        String query = "SELECT p.*, c.quantita FROM carrello_salvato c " +
                       "JOIN prodotti p ON c.id_prodotto = p.id WHERE c.id_utente = ? AND p.eliminato = false";
        
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, idUtente);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int disponibili = rs.getInt("quantita_magazzino");
                    int quantita = rs.getInt("quantita");
                    if (disponibili <= 0 || quantita <= 0) {
                        continue;
                    }
                    if (quantita > disponibili) {
                        quantita = disponibili;
                    }

                    Prodotto p = new Prodotto();
                    p.setId(rs.getInt("id"));
                    p.setNome(rs.getString("nome"));
                    p.setDescrizione(rs.getString("descrizione"));
                    p.setPrezzo(rs.getDouble("prezzo"));
                    p.setQuantitaMagazzino(disponibili);
                    p.setImmagineUrl(rs.getString("immagine_url"));
                    p.setCategoria(rs.getString("categoria"));
                    p.setFranchise(rs.getString("franchise"));
                    p.setBadge(rs.getString("badge"));

                    carrello.aggiungiProdotto(p, quantita);
                }
            }
        }
        return carrello;
    }

    /**
     * Riallinea il carrello in sessione al catalogo corrente:
     * aggiorna prezzi/dati, riduce le quantità oltre la disponibilità,
     * rimuove i prodotti esauriti o non più esistenti.
     * @return elenco di avvisi da mostrare all'utente (vuoto se tutto ok)
     */
    public List<String> sincronizzaCarrello(Carrello carrello) {
        List<String> avvisi = new ArrayList<>();
        if (carrello == null || carrello.getItems() == null) {
            return avvisi;
        }

        ProdottoDAO prodottoDAO = new ProdottoDAO();
        Iterator<ItemCarrello> it = carrello.getItems().iterator();
        while (it.hasNext()) {
            ItemCarrello item = it.next();
            Prodotto fresco = prodottoDAO.getProdottoById(item.getProdotto().getId());

            if (fresco == null) {
                it.remove();
                avvisi.add("Un prodotto nel carrello non è più disponibile ed è stato rimosso.");
                continue;
            }

            item.setProdotto(fresco);
            int disponibili = fresco.getQuantitaMagazzino();

            if (disponibili <= 0) {
                it.remove();
                avvisi.add("Il prodotto \"" + fresco.getNome() + "\" è esaurito ed è stato rimosso dal carrello.");
            } else if (item.getQuantita() > disponibili) {
                item.setQuantita(disponibili);
                avvisi.add("Per \"" + fresco.getNome() + "\" la disponibilità massima è di " + disponibili
                        + (disponibili == 1 ? " pezzo" : " pezzi") + ": la quantità nel carrello è stata aggiornata.");
            }
        }
        return avvisi;
    }
}