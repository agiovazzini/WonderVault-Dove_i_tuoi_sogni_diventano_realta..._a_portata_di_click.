package it.unisa.wondervault.bean;

import java.io.Serializable;
import java.math.BigDecimal;

/** Riga del carrello: associa un prodotto a una quantità. */
public class RigaCarrello implements Serializable {

    private static final long serialVersionUID = 1L;

    private Prodotto prodotto;
    private int quantita;

    public RigaCarrello() {
    }

    public RigaCarrello(Prodotto prodotto, int quantita) {
        this.prodotto = prodotto;
        this.quantita = quantita;
    }

    public Prodotto getProdotto() { return prodotto; }
    public void setProdotto(Prodotto prodotto) { this.prodotto = prodotto; }

    public int getQuantita() { return quantita; }
    public void setQuantita(int quantita) { this.quantita = quantita; }

    public BigDecimal getImporto() {
        if (prodotto == null) {
            return BigDecimal.ZERO;
        }
        return prodotto.getPrezzo().multiply(new BigDecimal(quantita));
    }
}
