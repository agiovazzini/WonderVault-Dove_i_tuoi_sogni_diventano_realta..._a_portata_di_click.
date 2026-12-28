package it.unisa.wondervault.bean;

import java.io.Serializable;
import java.math.BigDecimal;

/** Riga di un ordine: prodotto acquistato, quantità e prezzo unitario congelato. */
public class RigaOrdine implements Serializable {

    private static final long serialVersionUID = 1L;

    private Prodotto prodotto;
    private int quantita;
    private BigDecimal prezzoUnitario;

    public RigaOrdine() {
    }

    public RigaOrdine(Prodotto prodotto, int quantita, BigDecimal prezzoUnitario) {
        this.prodotto = prodotto;
        this.quantita = quantita;
        this.prezzoUnitario = prezzoUnitario;
    }

    public Prodotto getProdotto() { return prodotto; }
    public void setProdotto(Prodotto prodotto) { this.prodotto = prodotto; }

    public int getQuantita() { return quantita; }
    public void setQuantita(int quantita) { this.quantita = quantita; }

    public BigDecimal getPrezzoUnitario() { return prezzoUnitario != null ? prezzoUnitario : BigDecimal.ZERO; }
    public void setPrezzoUnitario(BigDecimal prezzoUnitario) { this.prezzoUnitario = prezzoUnitario; }

    public BigDecimal getImporto() {
        if (prezzoUnitario == null) return BigDecimal.ZERO;
        return prezzoUnitario.multiply(new BigDecimal(quantita));
    }
}
