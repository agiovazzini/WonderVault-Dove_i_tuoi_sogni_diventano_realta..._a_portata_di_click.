package it.unisa.wondervault.bean;

import java.io.Serializable;

/** Indirizzo di spedizione salvato da un Cliente nella propria rubrica (UC-3). */
public class Indirizzo implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private int idUtente;
    private String destinatario;
    private String via;
    private String civico;
    private String cap;
    private String citta;
    private String provincia;
    private String nazione;

    public Indirizzo() {
    }

    public Indirizzo(int id, int idUtente, String destinatario, String via, String civico,
                     String cap, String citta, String provincia, String nazione) {
        this.id = id;
        this.idUtente = idUtente;
        this.destinatario = destinatario;
        this.via = via;
        this.civico = civico;
        this.cap = cap;
        this.citta = citta;
        this.provincia = provincia;
        this.nazione = nazione;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdUtente() { return idUtente; }
    public void setIdUtente(int idUtente) { this.idUtente = idUtente; }

    public String getDestinatario() { return destinatario; }
    public void setDestinatario(String destinatario) { this.destinatario = destinatario; }

    public String getVia() { return via; }
    public void setVia(String via) { this.via = via; }

    public String getCivico() { return civico; }
    public void setCivico(String civico) { this.civico = civico; }

    public String getCap() { return cap; }
    public void setCap(String cap) { this.cap = cap; }

    public String getCitta() { return citta; }
    public void setCitta(String citta) { this.citta = citta; }

    public String getProvincia() { return provincia; }
    public void setProvincia(String provincia) { this.provincia = provincia; }

    public String getNazione() { return nazione; }
    public void setNazione(String nazione) { this.nazione = nazione; }

    @Override
    public String toString() {
        return destinatario + ", " + via + " " + civico + ", " + cap + " " + citta + " " + provincia + ", " + nazione;
    }
}
