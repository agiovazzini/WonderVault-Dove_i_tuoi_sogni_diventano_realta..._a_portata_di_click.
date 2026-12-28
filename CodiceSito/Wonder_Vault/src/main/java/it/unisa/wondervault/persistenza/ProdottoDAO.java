package it.unisa.wondervault.persistenza;

import it.unisa.wondervault.bean.Categoria;
import it.unisa.wondervault.bean.FiltroCatalogo;
import it.unisa.wondervault.bean.Franchise;
import it.unisa.wondervault.bean.Giacenza;
import it.unisa.wondervault.bean.ImmagineProdotto;
import it.unisa.wondervault.bean.Prodotto;
import it.unisa.wondervault.web.DataSourceProvider;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** Accesso a PRODOTTO, CATEGORIA, FRANCHISE, IMMAGINE_PRODOTTO, GIACENZA. Solo PreparedStatement. */
public class ProdottoDAO {

    /* ---------------- scrittura ---------------- */

    /** Inserisce prodotto, immagini e giacenza iniziale (chiamato dentro una transazione aperta). */
    public void salva(Prodotto p, List<ImmagineProdotto> immagini, Giacenza g, Connection conn) throws PersistenzaException {
        String sql = "INSERT INTO PRODOTTO (sku, titolo, descrizione, prezzo, attivo, data_inserimento, id_categoria, id_franchise) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, new String[]{"id_prodotto"})) {
            ps.setString(1, p.getSku());
            ps.setString(2, p.getTitolo());
            ps.setString(3, p.getDescrizione());
            ps.setBigDecimal(4, p.getPrezzo());
            ps.setBoolean(5, p.isAttivo());
            ps.setObject(6, p.getDataInserimento());
            ps.setInt(7, p.getCategoria() != null ? p.getCategoria().getId() : 0);
            if (p.getFranchise() != null) ps.setInt(8, p.getFranchise().getId()); else ps.setNull(8, java.sql.Types.INTEGER);
            if (ps.executeUpdate() == 0) {
                throw new PersistenzaException("Inserimento prodotto fallito");
            }
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) p.setId(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore salvataggio prodotto: " + e.getMessage(), e);
        }

        // immagini
        if (immagini != null) {
            String sqlImg = "INSERT INTO IMMAGINE_PRODOTTO (id_prodotto, url, principale) VALUES (?, ?, ?)";
            try (PreparedStatement psImg = conn.prepareStatement(sqlImg)) {
                for (ImmagineProdotto img : immagini) {
                    psImg.setInt(1, p.getId());
                    psImg.setString(2, img.getUrl());
                    psImg.setBoolean(3, img.isPrincipale());
                    psImg.addBatch();
                }
                psImg.executeBatch();
            } catch (SQLException e) {
                throw new PersistenzaException("Errore salvataggio immagini: " + e.getMessage(), e);
            }
        }

        // giacenza
        if (g != null) {
            String sqlG = "INSERT INTO GIACENZA (id_prodotto, quantita_disponibile, versione) VALUES (?, ?, ?)";
            try (PreparedStatement psG = conn.prepareStatement(sqlG)) {
                psG.setInt(1, p.getId());
                psG.setInt(2, g.getQuantitaDisp());
                psG.setInt(3, g.getVersione());
                if (psG.executeUpdate() == 0) {
                    throw new PersistenzaException("Inserimento giacenza fallito");
                }
            } catch (SQLException e) {
                throw new PersistenzaException("Errore salvataggio giacenza: " + e.getMessage(), e);
            }
        }
    }

    /** Aggiorna titolo, descrizione, prezzo, categoria, franchise (SKU non modificabile). */
    public void aggiorna(Prodotto p) throws PersistenzaException {
        String sql = "UPDATE PRODOTTO SET titolo=?, descrizione=?, prezzo=?, id_categoria=?, id_franchise=? WHERE id_prodotto=?";
        try (Connection conn = DataSourceProvider.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getTitolo());
            ps.setString(2, p.getDescrizione());
            ps.setBigDecimal(3, p.getPrezzo());
            ps.setInt(4, p.getCategoria() != null ? p.getCategoria().getId() : 0);
            if (p.getFranchise() != null) ps.setInt(5, p.getFranchise().getId()); else ps.setNull(5, java.sql.Types.INTEGER);
            ps.setInt(6, p.getId());
            if (ps.executeUpdate() == 0) {
                throw new PersistenzaException("Prodotto inesistente");
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore aggiornamento prodotto: " + e.getMessage(), e);
        }
    }

    /** Disattivazione logica (attivo=false). */
    public void disattiva(int idProdotto) throws PersistenzaException {
        String sql = "UPDATE PRODOTTO SET attivo=FALSE WHERE id_prodotto=?";
        try (Connection conn = DataSourceProvider.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idProdotto);
            if (ps.executeUpdate() == 0) {
                throw new PersistenzaException("Prodotto inesistente");
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore disattivazione prodotto: " + e.getMessage(), e);
        }
    }

    /* ---------------- lettura ---------------- */

    /** Ricerca per SKU, include prodotti disattivati. */
    public Prodotto trovaPerSku(String sku) throws PersistenzaException {
        String sql = "SELECT p.*, c.nome AS categoria_nome, f.nome AS franchise_nome "
                + "FROM PRODOTTO p LEFT JOIN CATEGORIA c ON p.id_categoria=c.id_categoria "
                + "LEFT JOIN FRANCHISE f ON p.id_franchise=f.id_franchise WHERE p.sku=?";
        try (Connection conn = DataSourceProvider.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, sku);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs, conn);
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore trovaPerSku: " + e.getMessage(), e);
        }
        return null;
    }

    /** Ricerca per id, include prodotti disattivati. */
    public Prodotto trovaPerId(int idProdotto) throws PersistenzaException {
        String sql = "SELECT p.*, c.nome AS categoria_nome, f.nome AS franchise_nome "
                + "FROM PRODOTTO p LEFT JOIN CATEGORIA c ON p.id_categoria=c.id_categoria "
                + "LEFT JOIN FRANCHISE f ON p.id_franchise=f.id_franchise WHERE p.id_prodotto=?";
        try (Connection conn = DataSourceProvider.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idProdotto);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs, conn);
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore trovaPerId: " + e.getMessage(), e);
        }
        return null;
    }

    /** Ricerca per parola chiave (solo attivi), paginata 20 a pagina, pagina >= 1. */
    public List<Prodotto> cercaPerParolaChiave(String testo, int pagina) throws PersistenzaException {
        String sql = "SELECT p.*, c.nome AS categoria_nome, f.nome AS franchise_nome "
                + "FROM PRODOTTO p LEFT JOIN CATEGORIA c ON p.id_categoria=c.id_categoria "
                + "LEFT JOIN FRANCHISE f ON p.id_franchise=f.id_franchise "
                + "WHERE p.attivo=TRUE AND (LOWER(p.titolo) LIKE ? OR LOWER(p.descrizione) LIKE ?) "
                + "ORDER BY p.id_prodotto LIMIT ? OFFSET ?";
        List<Prodotto> lista = new ArrayList<>();
        String like = "%" + testo.toLowerCase() + "%";
        int offset = (pagina - 1) * 20;
        try (Connection conn = DataSourceProvider.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, like);
            ps.setString(2, like);
            ps.setInt(3, 20);
            ps.setInt(4, offset);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(map(rs, conn));
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore cercaPerParolaChiave: " + e.getMessage(), e);
        }
        return lista;
    }

    /** Filtro per categoria/franchise/prezzo (solo attivi), paginato. */
    public List<Prodotto> filtra(FiltroCatalogo filtro, int pagina) throws PersistenzaException {
        StringBuilder sql = new StringBuilder(
            "SELECT p.*, c.nome AS categoria_nome, f.nome AS franchise_nome "
            + "FROM PRODOTTO p LEFT JOIN CATEGORIA c ON p.id_categoria=c.id_categoria "
            + "LEFT JOIN FRANCHISE f ON p.id_franchise=f.id_franchise "
            + "WHERE p.attivo=TRUE ");
        List<Object> params = new ArrayList<>();
        if (filtro.haCategoria()) {
            sql.append("AND p.id_categoria=? ");
            params.add(filtro.getIdCategoria());
        }
        if (filtro.haFranchise()) {
            sql.append("AND p.id_franchise=? ");
            params.add(filtro.getIdFranchise());
        }
        if (filtro.haPrezzoMin()) {
            sql.append("AND p.prezzo>=? ");
            params.add(filtro.getPrezzoMin());
        }
        if (filtro.haPrezzoMax()) {
            sql.append("AND p.prezzo<=? ");
            params.add(filtro.getPrezzoMax());
        }
        sql.append("ORDER BY p.id_prodotto LIMIT ? OFFSET ?");
        params.add(20);
        params.add((pagina - 1) * 20);

        List<Prodotto> lista = new ArrayList<>();
        try (Connection conn = DataSourceProvider.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                Object v = params.get(i);
                if (v instanceof Integer) ps.setInt(i + 1, (Integer) v);
                else if (v instanceof java.math.BigDecimal) ps.setBigDecimal(i + 1, (java.math.BigDecimal) v);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(map(rs, conn));
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore filtra: " + e.getMessage(), e);
        }
        return lista;
    }

    public List<Categoria> elencaCategorie() throws PersistenzaException {
        String sql = "SELECT * FROM CATEGORIA ORDER BY nome";
        List<Categoria> lista = new ArrayList<>();
        try (Connection conn = DataSourceProvider.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(new Categoria(rs.getInt("id_categoria"), rs.getString("nome")));
        } catch (SQLException e) {
            throw new PersistenzaException("Errore elencaCategorie: " + e.getMessage(), e);
        }
        return lista;
    }

    public List<Franchise> elencaFranchise() throws PersistenzaException {
        String sql = "SELECT * FROM FRANCHISE ORDER BY nome";
        List<Franchise> lista = new ArrayList<>();
        try (Connection conn = DataSourceProvider.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(new Franchise(rs.getInt("id_franchise"), rs.getString("nome")));
        } catch (SQLException e) {
            throw new PersistenzaException("Errore elencaFranchise: " + e.getMessage(), e);
        }
        return lista;
    }

    /* ---------------- mapping ---------------- */

    private Prodotto map(ResultSet rs, Connection conn) throws SQLException {
        Prodotto p = new Prodotto();
        p.setId(rs.getInt("id_prodotto"));
        p.setSku(rs.getString("sku"));
        p.setTitolo(rs.getString("titolo"));
        p.setDescrizione(rs.getString("descrizione"));
        p.setPrezzo(rs.getBigDecimal("prezzo"));
        p.setAttivo(rs.getBoolean("attivo"));
        p.setDataInserimento(rs.getDate("data_inserimento") != null
                ? rs.getDate("data_inserimento").toLocalDate() : null);
        String catNome = rs.getString("categoria_nome");
        if (catNome != null) p.setCategoria(new Categoria(rs.getInt("id_categoria"), catNome));
        String fraNome = rs.getString("franchise_nome");
        if (fraNome != null) p.setFranchise(new Franchise(rs.getInt("id_franchise"), fraNome));
        // immagini (solo principali per le liste; dettaglio le carica tutte)
        p.setImmagini(caricaImmagini(p.getId(), conn));
        p.setGiacenza(leggiGiacenza(p.getId(), conn));
        return p;
    }

    private List<ImmagineProdotto> caricaImmagini(int idProdotto, Connection conn) throws SQLException {
        List<ImmagineProdotto> lista = new ArrayList<>();
        String sql = "SELECT * FROM IMMAGINE_PRODOTTO WHERE id_prodotto=? ORDER BY principale DESC, id_immagine";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idProdotto);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ImmagineProdotto img = new ImmagineProdotto();
                    img.setId(rs.getInt("id_immagine"));
                    img.setIdProdotto(rs.getInt("id_prodotto"));
                    img.setUrl(rs.getString("url"));
                    img.setPrincipale(rs.getBoolean("principale"));
                    lista.add(img);
                }
            }
        }
        return lista;
    }

    private Giacenza leggiGiacenza(int idProdotto, Connection conn) throws SQLException {
        String sql = "SELECT * FROM GIACENZA WHERE id_prodotto=?";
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
        }
        return null;
    }
}
