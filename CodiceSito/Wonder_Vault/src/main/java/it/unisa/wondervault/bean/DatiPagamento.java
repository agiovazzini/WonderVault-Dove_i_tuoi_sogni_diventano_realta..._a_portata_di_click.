package it.unisa.wondervault.bean;

/** Dati di pagamento (mai memorizzati né scritti nei log). */
public class DatiPagamento {

    private String numeroCarta;
    private String intestatario;
    private String scadenza; // MM/AA
    private String cvv;

    public DatiPagamento() {
    }

    public DatiPagamento(String numeroCarta, String intestatario, String scadenza, String cvv) {
        this.numeroCarta = numeroCarta;
        this.intestatario = intestatario;
        this.scadenza = scadenza;
        this.cvv = cvv;
    }

    public String getNumeroCarta() { return numeroCarta; }
    public void setNumeroCarta(String numeroCarta) { this.numeroCarta = numeroCarta; }

    public String getIntestatario() { return intestatario; }
    public void setIntestatario(String intestatario) { this.intestatario = intestatario; }

    public String getScadenza() { return scadenza; }
    public void setScadenza(String scadenza) { this.scadenza = scadenza; }

    public String getCvv() { return cvv; }
    public void setCvv(String cvv) { this.cvv = cvv; }
}
