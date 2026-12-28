package it.unisa.wondervault.persistenza;

/** Errore del database (non controllata); produce la pagina di errore. */
public class PersistenzaException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public PersistenzaException(String message) {
        super(message);
    }

    public PersistenzaException(String message, Throwable cause) {
        super(message, cause);
    }
}
