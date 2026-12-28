package it.unisa.wondervault.bean;

import java.io.Serializable;

/** Giacenza di un prodotto (1:1 con PRODOTTO, colonna versione per concorrenza ottimistica UC-13). */
public class Giacenza implements Serializable {

    private static final long serialVersionUID = 1L;

    private int idProdotto;
    private int quantitaDisp;
    private int versione;

    public Giacenza() {
    }

    public Giacenza(int idProdotto, int quantitaDisp, int versione) {
        this.idProdotto = idProdotto;
        this.quantitaDisp = quantitaDisp;
        this.versione = versione;
    }

    public int getIdProdotto() { return idProdotto; }
    public void setIdProdotto(int idProdotto) { this.idProdotto = idProdotto; }

    public int getQuantitaDisp() { return quantitaDisp; }
    public void setQuantitaDisp(int quantitaDisp) { this.quantitaDisp = quantitaDisp; }

    public int getVersione() { return versione; }
    public void setVersione(int versione) { this.versione = versione; }
}
