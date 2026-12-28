package it.unisa.wondervault.inventario;

import it.unisa.wondervault.bean.Giacenza;
import it.unisa.wondervault.eccezioni.WonderVaultException.*;
import it.unisa.wondervault.web.Transazione;

import java.util.Map;

/**
 * Facade SS5 Gestione Inventario: soft check, blocco pessimistico delle giacenze,
 * decremento dopo pagamento, aggiornamento scorte con versione (UC-13).
 */
public interface GestioneInventario {

    boolean verificaDisponibilita(int idProdotto, int quantita)
            throws RisorsaNonTrovataException;

    Giacenza leggiGiacenza(int idProdotto)
            throws RisorsaNonTrovataException;

    void bloccaEVerifica(Transazione tx, Map<Integer, Integer> righe)
            throws StockInsufficientException;

    void decrementa(Transazione tx, Map<Integer, Integer> righe);

    void impostaScorte(String sku, int nuovaQuantita, int versioneAttesa)
            throws DatiNonValidiException, RisorsaNonTrovataException, ConflittoVersioneException;

    void creaGiacenza(Transazione tx, int idProdotto, int quantita);
}
