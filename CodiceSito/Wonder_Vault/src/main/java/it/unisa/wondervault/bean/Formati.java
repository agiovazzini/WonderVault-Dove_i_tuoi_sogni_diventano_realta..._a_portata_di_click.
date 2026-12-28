package it.unisa.wondervault.bean;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.regex.Pattern;

/**
 * Controlli comuni sui formati, raccolti in un'unica classe di utilità
 * riusata da tutte le Facade (ODD 3.1). Ogni metodo restituisce true se il
 * valore rispetta il formato della riga corrispondente.
 */
public final class Formati {

    private Formati() {
    }

    /* --------------------------- nominativi --------------------------- */

    /** nome/cognome: 1-50 caratteri, lettere (anche accentate), spazi, apostrofi, trattini; il primo è una lettera. */
    public static boolean nomeValido(String v) {
        if (v == null || v.isEmpty() || v.length() > 50) return false;
        if (!Character.isLetter(v.codePointAt(0))) return false;
        return NOME_PATTERN.matcher(v).matches();
    }

    public static boolean cognomeValido(String v) {
        return nomeValido(v);
    }

    private static final Pattern NOME_PATTERN = Pattern.compile(
        "^[\\p{L}][\\p{L}\\s'-]{0,49}$", Pattern.UNICODE_CHARACTER_CLASS);

    /* --------------------------- email --------------------------- */

    /** email: massimo 100 caratteri, forma locale@dominio.estensione. Confronto case-insensitive altrove. */
    public static boolean emailValida(String v) {
        if (v == null || v.isEmpty() || v.length() > 100) return false;
        return EMAIL_PATTERN.matcher(v).matches();
    }

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    /* --------------------------- password --------------------------- */

    /** password: 8-64 caratteri. */
    public static boolean passwordValida(String v) {
        return v != null && v.length() >= 8 && v.length() <= 64;
    }

    /* --------------------------- indirizzo --------------------------- */

    /** destinatario, via, città, nazione non vuoti; max 100, 100, 60, 60. */
    public static boolean destinatarioValido(String v) { return nonVuotoMax(v, 100); }
    public static boolean viaValido(String v) { return nonVuotoMax(v, 100); }
    public static boolean cittaValido(String v) { return nonVuotoMax(v, 60); }
    public static boolean nazioneValido(String v) { return nonVuotoMax(v, 60); }

    private static boolean nonVuotoMax(String v, int max) {
        return v != null && !v.trim().isEmpty() && v.length() <= max;
    }

    /** civico: 1-5 cifre, con eventuale lettera (es. 12, 12A, 12/B), oppure SNC. */
    public static boolean civicoValido(String v) {
        if (v == null) return false;
        String t = v.trim().toUpperCase();
        if ("SNC".equals(t)) return true;
        return CIVICO_PATTERN.matcher(t).matches();
    }

    private static final Pattern CIVICO_PATTERN = Pattern.compile("^\\d{1,5}([A-Z]|/[A-Z])?$");

    /** CAP: esattamente 5 cifre. */
    public static boolean capValido(String v) {
        return v != null && CAP_PATTERN.matcher(v).matches();
    }

    private static final Pattern CAP_PATTERN = Pattern.compile("^\\d{5}$");

    /** provincia: 2 lettere maiuscole. */
    public static boolean provinciaValido(String v) {
        return v != null && PROVINCIA_PATTERN.matcher(v).matches();
    }

    private static final Pattern PROVINCIA_PATTERN = Pattern.compile("^[A-Z]{2}$");

    /** indirizzoValido: tutti i campi del dato Indirizzo validi. */
    public static boolean indirizzoValido(Indirizzo d) {
        if (d == null) return false;
        return destinatarioValido(d.getDestinatario())
            && viaValido(d.getVia())
            && civicoValido(d.getCivico())
            && capValido(d.getCap())
            && cittaValido(d.getCitta())
            && provinciaValido(d.getProvincia())
            && nazioneValido(d.getNazione());
    }

    /* --------------------------- prodotto --------------------------- */

    /** SKU: 3-20 caratteri tra A-Z, 0-9 e trattino. */
    public static boolean skuValido(String v) {
        return v != null && SKU_PATTERN.matcher(v).matches();
    }

    private static final Pattern SKU_PATTERN = Pattern.compile("^[A-Z0-9-]{3,20}$");

    /** titolo: 1-100 caratteri. */
    public static boolean titoloValido(String v) {
        return v != null && !v.trim().isEmpty() && v.length() <= 100;
    }

    /** descrizione: facoltativa, massimo 2000 caratteri. */
    public static boolean descrizioneValido(String v) {
        return v == null || v.length() <= 2000;
    }

    /** prezzo: > 0, <= 99999.99, al più 2 decimali. */
    public static boolean prezzoValido(BigDecimal v) {
        if (v == null) return false;
        if (v.compareTo(BigDecimal.ZERO) <= 0) return false;
        if (v.compareTo(new BigDecimal("99999.99")) > 0) return false;
        return v.scale() <= 2;
    }

    /** prodottoValido: tutti i campi di DatiProdotto validi (eccetto immagini, validate a parte). */
    public static boolean prodottoValido(DatiProdotto d) {
        if (d == null) return false;
        return skuValido(d.getSku())
            && titoloValido(d.getTitolo())
            && descrizioneValido(d.getDescrizione())
            && prezzoValido(d.getPrezzo())
            && d.getIdCategoria() != null && d.getIdCategoria() > 0
            && d.getQuantitaIniziale() != null && d.getQuantitaIniziale() >= 0;
    }

    /* --------------------------- quantità --------------------------- */

    /** quantità: intero; almeno 1 nel carrello, almeno 0 in giacenza. */
    public static boolean quantitaCarrelloValida(Integer q) {
        return q != null && q >= 1;
    }

    public static boolean quantitaGiacenzaValida(Integer q) {
        return q != null && q >= 0;
    }

    /* --------------------------- ricerca / filtri --------------------------- */

    /** parola chiave: 1-100 caratteri non tutti spazi. */
    public static boolean parolaChiaveValida(String v) {
        if (v == null || v.isEmpty() || v.length() > 100) return false;
        return v.trim().length() > 0;
    }

    /** fascia di prezzo: min >= 0 e max >= min; ciascun estremo facoltativo. */
    public static boolean fasciaPrezzoValida(BigDecimal min, BigDecimal max) {
        if (min != null && min.compareTo(BigDecimal.ZERO) < 0) return false;
        if (max != null && max.compareTo(BigDecimal.ZERO) < 0) return false;
        if (min != null && max != null && min.compareTo(max) > 0) return false;
        return true;
    }

    /* --------------------------- codice sconto --------------------------- */

    /** codice sconto: 4-20 caratteri alfanumerici (input convertito in maiuscolo altrove). */
    public static boolean codiceScontoValido(String v) {
        return v != null && CODICE_SCONTO_PATTERN.matcher(v).matches();
    }

    private static final Pattern CODICE_SCONTO_PATTERN = Pattern.compile("^[A-Z0-9]{4,20}$");

    /* --------------------------- tracking --------------------------- */

    /** tracking number: 8-30 caratteri tra A-Z e 0-9. */
    public static boolean trackingValido(String v) {
        return v != null && TRACKING_PATTERN.matcher(v).matches();
    }

    private static final Pattern TRACKING_PATTERN = Pattern.compile("^[A-Z0-9]{8,30}$");

    /* --------------------------- pagamento --------------------------- */

    /** numero carta: 16 cifre. */
    public static boolean numeroCartaValido(String v) {
        return v != null && CARTA_PATTERN.matcher(v).matches();
    }

    private static final Pattern CARTA_PATTERN = Pattern.compile("^\\d{16}$");

    /** intestatario: non vuoto. */
    public static boolean intestatarioValido(String v) {
        return v != null && !v.trim().isEmpty();
    }

    /** scadenza MM/AA non passata. */
    public static boolean scadenzaValida(String v) {
        if (v == null) return false;
        if (!SCADENZA_PATTERN.matcher(v).matches()) return false;
        String[] parti = v.split("/");
        int mese = Integer.parseInt(parti[0]);
        int anno = Integer.parseInt(parti[1]);
        if (mese < 1 || mese > 12) return false;
        LocalDate oggi = LocalDate.now();
        int annoCorrente = oggi.getYear() % 100;
        int meseCorrente = oggi.getMonthValue();
        if (anno < annoCorrente) return false;
        if (anno == annoCorrente && mese < meseCorrente) return false;
        return true;
    }

    private static final Pattern SCADENZA_PATTERN = Pattern.compile("^(0[1-9]|1[0-2])/\\d{2}$");

    /** CVV: 3 cifre. */
    public static boolean cvvValido(String v) {
        return v != null && CVV_PATTERN.matcher(v).matches();
    }

    private static final Pattern CVV_PATTERN = Pattern.compile("^\\d{3}$");

    /** datiPagamento: tutti i campi validi. */
    public static boolean datiPagamentoValidi(DatiPagamento dp) {
        if (dp == null) return false;
        return numeroCartaValido(dp.getNumeroCarta())
            && intestatarioValido(dp.getIntestatario())
            && scadenzaValida(dp.getScadenza())
            && cvvValido(dp.getCvv());
    }

    /* --------------------------- checkout --------------------------- */

    public static boolean checkoutValido(DatiCheckout dc) {
        if (dc == null) return false;
        if (dc.getIndirizzo() == null) return false;
        if (!indirizzoValido(dc.getIndirizzo())) return false;
        if (dc.getMetodo() == null) return false;
        if (!datiPagamentoValidi(dc.getDatiPagamento())) return false;
        return true;
    }

    /* --------------------------- arrotondamento --------------------------- */

    /** Arrotonda a 2 decimali con HALF_UP. */
    public static BigDecimal money(BigDecimal v) {
        if (v == null) return BigDecimal.ZERO;
        return v.setScale(2, RoundingMode.HALF_UP);
    }
}
