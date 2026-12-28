package it.unisa.wondervault.ordini;

import it.unisa.wondervault.bean.Carrello;
import it.unisa.wondervault.bean.Cliente;
import it.unisa.wondervault.eccezioni.WonderVaultException.*;

import java.math.BigDecimal;

/**
 * Facade SS6 Gestione Carrello: aggiunta, rimozione, codice sconto, calcoli
 * importi - UC-6, UC-7, UC-8.
 */
public interface GestioneCarrello {

    int aggiungiProdotto(Carrello carrello, int idProdotto, int quantita)
            throws DatiNonValidiException, RisorsaNonTrovataException,
            ProdottoNonDisponibileException, StockInsufficientException;

    void rimuoviProdotto(Carrello carrello, int idProdotto)
            throws RisorsaNonTrovataException;

    void applicaCodiceSconto(Carrello carrello, Cliente cliente, String codice)
            throws CarrelloVuotoException, CodiceScontoNonValidoException;

    BigDecimal calcolaSubtotale(Carrello carrello);

    BigDecimal calcolaSpedizione(Carrello carrello);

    BigDecimal calcolaSconto(Carrello carrello);

    BigDecimal calcolaTotale(Carrello carrello);
}
