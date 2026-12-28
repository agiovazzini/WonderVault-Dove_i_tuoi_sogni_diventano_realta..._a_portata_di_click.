package it.unisa.wondervault.bean;

/** Dati di checkout: indirizzo, metodo e dati di pagamento (UC-9). */
public class DatiCheckout {

    private Indirizzo indirizzo;
    private MetodoPagamento metodo;
    private DatiPagamento datiPagamento;

    public DatiCheckout() {
    }

    public DatiCheckout(Indirizzo indirizzo, MetodoPagamento metodo, DatiPagamento datiPagamento) {
        this.indirizzo = indirizzo;
        this.metodo = metodo;
        this.datiPagamento = datiPagamento;
    }

    public Indirizzo getIndirizzo() { return indirizzo; }
    public void setIndirizzo(Indirizzo indirizzo) { this.indirizzo = indirizzo; }

    public MetodoPagamento getMetodo() { return metodo; }
    public void setMetodo(MetodoPagamento metodo) { this.metodo = metodo; }

    public DatiPagamento getDatiPagamento() { return datiPagamento; }
    public void setDatiPagamento(DatiPagamento datiPagamento) { this.datiPagamento = datiPagamento; }
}
