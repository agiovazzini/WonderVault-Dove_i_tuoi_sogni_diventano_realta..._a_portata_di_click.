package it.unisa.wondervault.esterni;

/**
 * Interfaccia verso il servizio di posta (Adapter). Invio asincrono; gli errori
 * sono registrati nel log e l'invio è ritentato.
 */
public interface EmailService_Boundary {
    void inviaNotificaSpedizione(String email, int numero, String trackingNumber);
}
