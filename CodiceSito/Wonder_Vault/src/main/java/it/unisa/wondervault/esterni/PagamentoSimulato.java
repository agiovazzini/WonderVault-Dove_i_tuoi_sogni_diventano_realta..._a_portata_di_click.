package it.unisa.wondervault.esterni;

import it.unisa.wondervault.bean.DatiPagamento;
import it.unisa.wondervault.bean.MetodoPagamento;
import java.math.BigDecimal;
import java.util.UUID;

/**
 * Realizzazione simulata di Pagamento_Boundary. Rifiuta la carta
 * 4000000000000002, autorizza le altre in formato valido. Supporta una modalità
 * "non disponibile" configurabile (per test di guasto gestore).
 */
public class PagamentoSimulato implements Pagamento_Boundary {

    private boolean nonDisponibile = false;

    public void setNonDisponibile(boolean nonDisponibile) {
        this.nonDisponibile = nonDisponibile;
    }

    public boolean isNonDisponibile() {
        return nonDisponibile;
    }

    @Override
    public Esito autorizzaPagamento(BigDecimal importo, MetodoPagamento metodo, DatiPagamento dati) {
        if (nonDisponibile) {
            return new Esito(false, null);
        }
        String numero = dati != null ? dati.getNumeroCarta() : null;
        // Carta rifiutata per test (TCS UC-9)
        if ("4000000000000002".equals(numero)) {
            return new Esito(false, null);
        }
        // Altre carte in formato valido: autorizzate
        if (numero != null && numero.matches("\\d{16}")) {
            return new Esito(true, "TXN-SIM-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        }
        return new Esito(false, null);
    }
}
