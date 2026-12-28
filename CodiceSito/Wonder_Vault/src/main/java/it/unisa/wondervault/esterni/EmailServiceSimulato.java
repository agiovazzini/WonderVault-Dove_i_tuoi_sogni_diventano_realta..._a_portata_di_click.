package it.unisa.wondervault.esterni;

import java.util.logging.Logger;

/**
 * Realizzazione simulata di EmailService_Boundary. Logga la notifica invece di
 * inviarla realmente. Gli errori (simulati) sono loggati e l'invio ritentato.
 */
public class EmailServiceSimulato implements EmailService_Boundary {

    private static final Logger LOG = Logger.getLogger(EmailServiceSimulato.class.getName());

    private boolean fallimento = false;

    public void setFallimento(boolean fallimento) {
        this.fallimento = fallimento;
    }

    @Override
    public void inviaNotificaSpedizione(String email, int numero, String trackingNumber) {
        try {
            if (fallimento) {
                throw new RuntimeException("Server SMTP non disponibile (simulato)");
            }
            LOG.info("[EMAIL] Notifica spedizione inviata a " + email
                    + " per ordine #" + numero + " tracking " + trackingNumber);
        } catch (RuntimeException e) {
            LOG.warning("[EMAIL] Invio fallito per ordine #" + numero + ": " + e.getMessage()
                    + " - invio ritentato (asincrono)");
        }
    }
}
