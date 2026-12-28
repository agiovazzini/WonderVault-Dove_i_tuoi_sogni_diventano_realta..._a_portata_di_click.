package it.unisa.wondervault.bean;

import java.io.Serializable;

/** Dati di consegna dell'ordine. trackingNumber valorizzato solo se SPEDITO. */
public class Spedizione implements Serializable {

    private static final long serialVersionUID = 1L;

    private int numeroOrdine;
    private String indirizzo;
    private String trackingNumber;

    public Spedizione() {
    }

    public int getNumeroOrdine() { return numeroOrdine; }
    public void setNumeroOrdine(int numeroOrdine) { this.numeroOrdine = numeroOrdine; }

    public String getIndirizzo() { return indirizzo; }
    public void setIndirizzo(String indirizzo) { this.indirizzo = indirizzo; }

    public String getTrackingNumber() { return trackingNumber; }
    public void setTrackingNumber(String trackingNumber) { this.trackingNumber = trackingNumber; }

    public boolean haTracking() { return trackingNumber != null && !trackingNumber.isEmpty(); }
}
