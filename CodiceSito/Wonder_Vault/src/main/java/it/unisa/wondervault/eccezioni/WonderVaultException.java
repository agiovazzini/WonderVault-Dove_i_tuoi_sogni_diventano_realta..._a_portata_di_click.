package it.unisa.wondervault.eccezioni;

import java.util.ArrayList;
import java.util.List;

/**
 * Eccezione base di business di WonderVault. Tutte le eccezioni di dominio
 * estendono questa classe. Non è una eccezione controllata (unchecked) per
 * evitare di appesantire le firme delle Facade, ma è documentata nei tag
 * {@code @exception} dei contratti OCL.
 */
public class WonderVaultException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final List<String> campi;

    public WonderVaultException() {
        super();
        this.campi = new ArrayList<>();
    }

    public WonderVaultException(String message) {
        super(message);
        this.campi = new ArrayList<>();
    }

    public WonderVaultException(String message, Throwable cause) {
        super(message, cause);
        this.campi = new ArrayList<>();
    }

    public WonderVaultException(List<String> campi, String message) {
        super(message);
        this.campi = campi != null ? campi : new ArrayList<>();
    }

    public List<String> getCampi() {
        return campi;
    }

    public void addCampo(String campo) {
        if (campo != null) {
            this.campi.add(campo);
        }
    }

    /* ------------------------------------------------------------------ */
    /* Eccezioni di business                                              */
    /* ------------------------------------------------------------------ */

    /** Uno o più campi mancanti o in formato errato; riporta l'elenco dei campi. */
    public static class DatiNonValidiException extends WonderVaultException {
        private static final long serialVersionUID = 1L;
        public DatiNonValidiException(String message) { super(message); }
        public DatiNonValidiException(List<String> campi, String message) { super(campi, message); }
    }

    /** Registrazione con e-mail già presente. */
    public static class EmailGiaRegistrataException extends WonderVaultException {
        private static final long serialVersionUID = 1L;
        public EmailGiaRegistrataException(String message) { super(message); }
    }

    /** Credenziali errate (messaggio generico che non rivela quale dato è errato). */
    public static class AccessoNegatoException extends WonderVaultException {
        private static final long serialVersionUID = 1L;
        public AccessoNegatoException(String message) { super(message); }
    }

    /** Prodotto, indirizzo od ordine inesistente, o non appartenente all'utente. */
    public static class RisorsaNonTrovataException extends WonderVaultException {
        private static final long serialVersionUID = 1L;
        public RisorsaNonTrovataException(String message) { super(message); }
    }

    /** Inserimento di un prodotto con SKU già esistente. */
    public static class SkuDuplicatoException extends WonderVaultException {
        private static final long serialVersionUID = 1L;
        public SkuDuplicatoException(String message) { super(message); }
    }

    /** Operazione non ammessa nello stato corrente (es. prodotto già disattivato, ordine già spedito). */
    public static class StatoNonValidoException extends WonderVaultException {
        private static final long serialVersionUID = 1L;
        public StatoNonValidoException(String message) { super(message); }
    }

    /** Aggiunta al carrello di un prodotto disattivato. */
    public static class ProdottoNonDisponibileException extends WonderVaultException {
        private static final long serialVersionUID = 1L;
        public ProdottoNonDisponibileException(String message) { super(message); }
    }

    /** Quantità richiesta superiore alla giacenza; riporta prodotto e disponibilità massima. */
    public static class StockInsufficientException extends WonderVaultException {
        private static final long serialVersionUID = 1L;
        private final Integer idProdotto;
        private final Integer quantitaMassima;
        public StockInsufficientException(String message) {
            super(message);
            this.idProdotto = null;
            this.quantitaMassima = null;
        }
        public StockInsufficientException(String message, Integer idProdotto, Integer quantitaMassima) {
            super(message);
            this.idProdotto = idProdotto;
            this.quantitaMassima = quantitaMassima;
        }
        public Integer getIdProdotto() { return idProdotto; }
        public Integer getQuantitaMassima() { return quantitaMassima; }
    }

    /** La giacenza è cambiata dopo la lettura del Gestore (UC-13). */
    public static class ConflittoVersioneException extends WonderVaultException {
        private static final long serialVersionUID = 1L;
        public ConflittoVersioneException(String message) { super(message); }
    }

    /** Codice inesistente, scaduto o non attivo. */
    public static class CodiceScontoNonValidoException extends WonderVaultException {
        private static final long serialVersionUID = 1L;
        public CodiceScontoNonValidoException(String message) { super(message); }
    }

    /** Checkout con carrello senza righe. */
    public static class CarrelloVuotoException extends WonderVaultException {
        private static final long serialVersionUID = 1L;
        public CarrelloVuotoException(String message) { super(message); }
    }

    /** Pagamento rifiutato o gestore non disponibile. */
    public static class PagamentoRifiutatoException extends WonderVaultException {
        private static final long serialVersionUID = 1L;
        public PagamentoRifiutatoException(String message) { super(message); }
    }

    /** Errore del database (non controllata); produce la pagina di errore. */
    public static class PersistenzaException extends WonderVaultException {
        private static final long serialVersionUID = 1L;
        public PersistenzaException(String message) { super(message); }
        public PersistenzaException(String message, Throwable cause) { super(message, cause); }
    }
}
