package it.unisa.wondervault.ordini;

import it.unisa.wondervault.bean.Cliente;
import it.unisa.wondervault.bean.Carrello;
import it.unisa.wondervault.bean.DatiCheckout;
import it.unisa.wondervault.bean.Ordine;
import it.unisa.wondervault.eccezioni.WonderVaultException.*;

import java.util.List;

/**
 * Facade SS6 Gestione Ordini: checkout, storico e spedizioni - UC-9, UC-10, UC-14.
 */
public interface GestioneOrdini {

    Ordine finalizzaOrdine(Cliente cliente, Carrello carrello, DatiCheckout dati)
            throws CarrelloVuotoException, DatiNonValidiException, RisorsaNonTrovataException,
            CodiceScontoNonValidoException, ProdottoNonDisponibileException,
            StockInsufficientException, PagamentoRifiutatoException;

    List<Ordine> elencaOrdini(Cliente cliente);

    List<Ordine> elencaOrdiniDaEvadere();

    void spedisciOrdine(int numero, String trackingNumber)
            throws DatiNonValidiException, RisorsaNonTrovataException, StatoNonValidoException;
}
