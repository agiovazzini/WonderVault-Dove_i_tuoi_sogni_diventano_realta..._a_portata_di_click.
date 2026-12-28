package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import model.Prodotto;

public class ProdottoDAO {

	private Connection getConnection() throws SQLException {
        try {
            Context initCtx = new InitialContext();
            Context envCtx = (Context) initCtx.lookup("java:comp/env");
            DataSource ds = (DataSource) envCtx.lookup("jdbc/wondervault_db"); 
            return ds.getConnection();
        } catch (NamingException e) {
            throw new SQLException("Errore JNDI: impossibile connettersi al DataSource", e);
        }
    }

    // Converte la riga corrente del ResultSet in un oggetto Prodotto
    private Prodotto mapProdotto(ResultSet rs) throws SQLException {
        Prodotto p = new Prodotto();
        p.setId(rs.getInt("id"));
        p.setNome(rs.getString("nome"));
        p.setDescrizione(rs.getString("descrizione"));
        p.setPrezzo(rs.getDouble("prezzo"));
        p.setQuantitaMagazzino(rs.getInt("quantita_magazzino"));
        p.setImmagineUrl(rs.getString("immagine_url"));
        p.setCategoria(rs.getString("categoria"));
        p.setFranchise(rs.getString("franchise"));
        p.setBadge(rs.getString("badge"));
        return p;
    }
	
    /**
     * Recupera tutti i prodotti Disney presenti nel database
     * @return List<Prodotto> una lista di oggetti Prodotto
     */
	public List<Prodotto> getAllProdotti() {
        List<Prodotto> listaProdotti = new ArrayList<>();
        String query = "SELECT * FROM prodotti WHERE eliminato = false ORDER BY id ASC"; 

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                listaProdotti.add(mapProdotto(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listaProdotti;
    }

    
    // Recupera un singolo prodotto in base al suo ID
    public Prodotto getProdottoById(int id) {
        Prodotto prodotto = null;
        String query = "SELECT * FROM prodotti WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setInt(1, id); // Sostituisce il primo punto interrogativo con l'id passato come parametro
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    prodotto = mapProdotto(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("Errore nel metodo getProdottoById di ProdottoDAO:");
            e.printStackTrace();
        }

        return prodotto;
    }
    
    public List<Prodotto> cercaProdotti(String parolaChiave) {
        List<Prodotto> listaRisultati = new ArrayList<>();
      
        String query = "SELECT * FROM prodotti WHERE (nome LIKE ? OR descrizione LIKE ? OR categoria LIKE ? OR franchise LIKE ?) AND eliminato = false ORDER BY id ASC";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
        		
        		// Il simbolo % indica al DB di cercare la parola in qualsiasi posizione (inizio, centro, fine)
            String parametroRicerca = "%" + parolaChiave + "%";
            ps.setString(1, parametroRicerca);
            ps.setString(2, parametroRicerca);
            ps.setString(3, parametroRicerca);
            ps.setString(4, parametroRicerca);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    listaRisultati.add(mapProdotto(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listaRisultati;
    }
    
    public List<Prodotto> getProdottiPerCategoria(String categoria) {
        List<Prodotto> lista = new ArrayList<>();
        String query;
    
        // Se la categoria è nulla o vuota, mostriamo A PRIORI tutti i prodotti
        boolean mostraTutto = (categoria == null || categoria.trim().isEmpty());
        
        if (mostraTutto) {
            query = "SELECT * FROM prodotti WHERE eliminato = false ORDER BY id ASC";
        } else {
            query = "SELECT * FROM prodotti WHERE LOWER(REPLACE(categoria, ' ', '')) = LOWER(REPLACE(?, ' ', '')) AND eliminato = false ORDER BY id ASC";
        }

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            if (!mostraTutto) {
                ps.setString(1, categoria.trim());
            }
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapProdotto(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    /**
     * Catalogo con filtri combinabili: categoria, franchise e ordinamento per prezzo.
     * Valori null/vuoti (o "tutti"/"tutte") disattivano il relativo filtro.
     */
    public List<Prodotto> getProdottiFiltrati(String categoria, String franchise, String prezzo) {
        List<Prodotto> lista = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM prodotti WHERE eliminato = false");
        List<String> parametri = new ArrayList<>();

        if (categoria != null && !categoria.trim().isEmpty() && !"tutti".equalsIgnoreCase(categoria.trim())) {
            sql.append(" AND LOWER(REPLACE(categoria, ' ', '')) = LOWER(REPLACE(?, ' ', ''))");
            parametri.add(categoria.trim());
        }

        if (franchise != null && !franchise.trim().isEmpty() && !"tutte".equalsIgnoreCase(franchise.trim())) {
            sql.append(" AND LOWER(franchise) = LOWER(?)");
            parametri.add(franchise.trim());
        }

        if ("asc".equalsIgnoreCase(prezzo)) {
            sql.append(" ORDER BY prezzo ASC, id ASC");
        } else if ("desc".equalsIgnoreCase(prezzo)) {
            sql.append(" ORDER BY prezzo DESC, id ASC");
        } else {
            sql.append(" ORDER BY id ASC");
        }

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < parametri.size(); i++) {
                ps.setString(i + 1, parametri.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapProdotto(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    /**
     * Elenco delle franchise presenti a catalogo (per il menu a tendina).
     */
    public List<String> getAllFranchises() {
        List<String> lista = new ArrayList<>();
        String query = "SELECT DISTINCT franchise FROM prodotti WHERE eliminato = false AND franchise IS NOT NULL AND franchise <> '' ORDER BY franchise ASC";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(rs.getString("franchise"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    
    // METODI PER ADMIN
    public boolean inserisciProdotto(model.Prodotto p) {
        String query = "INSERT INTO prodotti (nome, descrizione, prezzo, quantita_magazzino, immagine_url, categoria, franchise, badge) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, p.getNome());
            ps.setString(2, p.getDescription());
            ps.setDouble(3, p.getPrezzo());
            ps.setInt(4, p.getQuantitaMagazzino());
            ps.setString(5, p.getImmagineUrl());
            ps.setString(6, p.getCategoria());
            ps.setString(7, (p.getFranchise() == null || p.getFranchise().trim().isEmpty()) ? "Disney" : p.getFranchise().trim());
            ps.setString(8, (p.getBadge() == null || p.getBadge().trim().isEmpty()) ? null : p.getBadge().trim());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean modificaProdotto(model.Prodotto p) {
        String query = "UPDATE prodotti SET nome=?, descrizione=?, prezzo=?, quantita_magazzino=?, immagine_url=?, categoria=?, franchise=?, badge=? WHERE id=?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, p.getNome());
            ps.setString(2, p.getDescription());
            ps.setDouble(3, p.getPrezzo());
            ps.setInt(4, p.getQuantitaMagazzino());
            ps.setString(5, p.getImmagineUrl());
            ps.setString(6, p.getCategoria());
            ps.setString(7, (p.getFranchise() == null || p.getFranchise().trim().isEmpty()) ? "Disney" : p.getFranchise().trim());
            ps.setString(8, (p.getBadge() == null || p.getBadge().trim().isEmpty()) ? null : p.getBadge().trim());
            ps.setInt(9, p.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminaProdotto(int id) {
        String query = "UPDATE prodotti SET eliminato = true WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<Prodotto> getProdottiPiuVenduti(int limit) {
        List<Prodotto> topProdotti = new ArrayList<>();
        
        // La query magica che incrocia prodotti e vendite
        String query = "SELECT p.*, SUM(d.quantita) AS totale_vendite " +
                       "FROM prodotti p " +
                       "JOIN dettaglio_ordini d ON p.id = d.id_prodotto " +
                       "WHERE p.eliminato = false " +
                       "GROUP BY p.id " +
                       "ORDER BY totale_vendite DESC, p.id ASC " +
                       "LIMIT ?";
                       
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
             
            ps.setInt(1, limit);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    topProdotti.add(mapProdotto(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return topProdotti;
    }
}
