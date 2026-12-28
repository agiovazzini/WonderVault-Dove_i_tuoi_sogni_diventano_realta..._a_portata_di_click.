package it.unisa.wondervault.inventario;

import it.unisa.wondervault.bean.Giacenza;
import it.unisa.wondervault.eccezioni.WonderVaultException.*;
import it.unisa.wondervault.persistenza.GiacenzaDAO;
import it.unisa.wondervault.persistenza.ProdottoDAO;
import it.unisa.wondervault.web.Transazione;

import java.util.Map;
import java.util.TreeMap;

/**
 * Realizzazione di GestioneInventario. Non dipende da altri sottosistemi
 * applicativi.
 */
public class GestioneInventarioImpl implements GestioneInventario {

    private final GiacenzaDAO giacenzaDAO = new GiacenzaDAO();
    private final ProdottoDAO prodottoDAO = new ProdottoDAO();

    @Override
    public boolean verificaDisponibilita(int idProdotto, int quantita)
            throws RisorsaNonTrovataException {
        if (quantita <= 0) throw new IllegalArgumentException("quantita deve essere > 0");
        Giacenza g = giacenzaDAO.leggi(idProdotto, null);
        if (g == null) {
            throw new RisorsaNonTrovataException("Prodotto senza giacenza: id=" + idProdotto);
        }
        return g.getQuantitaDisp() >= quantita;
    }

    @Override
    public Giacenza leggiGiacenza(int idProdotto) throws RisorsaNonTrovataException {
        Giacenza g = giacenzaDAO.leggi(idProdotto, null);
        if (g == null) {
            throw new RisorsaNonTrovataException("Prodotto senza giacenza: id=" + idProdotto);
        }
        return g;
    }

    @Override
    public void bloccaEVerifica(Transazione tx, Map<Integer, Integer> righe)
            throws StockInsufficientException {
        if (tx == null || !tx.isAperta()) throw new IllegalStateException("Transazione non aperta");
        if (righe == null || righe.isEmpty()) throw new IllegalStateException("Righe vuote");
        // blocca in ordine crescente di id prodotto per evitare deadlock
        Map<Integer, Integer> ordinate = new TreeMap<>(righe);
        for (Map.Entry<Integer, Integer> e : ordinate.entrySet()) {
            int idProdotto = e.getKey();
            int qta = e.getValue();
            Giacenza g = giacenzaDAO.blocca(idProdotto, tx.getConnection());
            if (g == null) {
                throw new StockInsufficientException("Prodotto senza giacenza: id=" + idProdotto, idProdotto, 0);
            }
            if (g.getQuantitaDisp() < qta) {
                throw new StockInsufficientException(
                    "Quantità insufficiente per prodotto id=" + idProdotto
                    + " (richieste " + qta + ", disponibili " + g.getQuantitaDisp() + ")",
                    idProdotto, g.getQuantitaDisp());
            }
        }
    }

    @Override
    public void decrementa(Transazione tx, Map<Integer, Integer> righe) {
        if (tx == null || !tx.isAperta()) throw new IllegalStateException("Transazione non aperta");
        try {
            giacenzaDAO.decrementa(righe, tx.getConnection());
        } catch (Exception e) {
            throw new RuntimeException("Errore decremento giacenze: " + e.getMessage(), e);
        }
    }

    @Override
    public void impostaScorte(String sku, int nuovaQuantita, int versioneAttesa)
            throws DatiNonValidiException, RisorsaNonTrovataException, ConflittoVersioneException {
        if (nuovaQuantita < 0) {
            throw new DatiNonValidiException(java.util.Collections.singletonList("quantita"),
                    "La quantità non può essere negativa");
        }
        try {
            Transazione tx = Transazione.inizia();
            try {
                boolean ok = giacenzaDAO.aggiornaSeVersione(sku, nuovaQuantita, nuovaQuantita >= 0 ? versioneAttesa : -1,
                        tx.getConnection(), prodottoDAO);
                if (!ok) {
                    throw new RisorsaNonTrovataException("SKU non trovato: " + sku);
                }
                tx.commit();
            } catch (ConflittoVersioneException e) {
                tx.rollback();
                throw e;
            } catch (Exception e) {
                tx.rollback();
                throw new PersistenzaException("Errore aggiornamento scorte: " + e.getMessage(), e);
            }
        } catch (ConflittoVersioneException | RisorsaNonTrovataException | DatiNonValidiException e) {
            throw e;
        } catch (PersistenzaException e) {
            throw e;
        } catch (Exception e) {
            throw new PersistenzaException("Errore impostaScorte: " + e.getMessage(), e);
        }
    }

    @Override
    public void creaGiacenza(Transazione tx, int idProdotto, int quantita) {
        if (tx == null || !tx.isAperta()) throw new IllegalStateException("Transazione non aperta");
        if (quantita < 0) throw new IllegalArgumentException("quantita >= 0");
        try {
            giacenzaDAO.crea(idProdotto, quantita, tx.getConnection());
        } catch (Exception e) {
            throw new RuntimeException("Errore creazione giacenza: " + e.getMessage(), e);
        }
    }
}
