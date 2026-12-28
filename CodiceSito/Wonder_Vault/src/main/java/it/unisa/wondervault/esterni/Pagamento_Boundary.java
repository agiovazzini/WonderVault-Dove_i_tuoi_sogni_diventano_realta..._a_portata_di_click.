package it.unisa.wondervault.esterni;

import it.unisa.wondervault.bean.DatiPagamento;
import it.unisa.wondervault.bean.MetodoPagamento;
import java.math.BigDecimal;

/**
 * Interfaccia verso il gestore esterno dei pagamenti (Bridge). La realizzazione
 * simulata restituisce esito (autorizzato o rifiutato) e un idTransazione,
 * senza contattare circuiti reali. La carta 4000000000000002 è rifiutata.
 */
public interface Pagamento_Boundary {

    /** Risultato di un'autorizzazione di pagamento. */
    class Esito {
        public final boolean autorizzato;
        public final String idTransazione; // non nullo se autorizzato
        public Esito(boolean autorizzato, String idTransazione) {
            this.autorizzato = autorizzato;
            this.idTransazione = idTransazione;
        }
    }

    Esito autorizzaPagamento(BigDecimal importo, MetodoPagamento metodo, DatiPagamento dati);
}
