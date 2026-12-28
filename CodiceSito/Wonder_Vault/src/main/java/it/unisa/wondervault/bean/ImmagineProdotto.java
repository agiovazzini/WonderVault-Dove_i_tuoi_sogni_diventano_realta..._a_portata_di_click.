package it.unisa.wondervault.bean;

import java.io.Serializable;

public class ImmagineProdotto implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private int idProdotto;
    private String url;
    private boolean principale;

    public ImmagineProdotto() {
    }

    public ImmagineProdotto(int id, int idProdotto, String url, boolean principale) {
        this.id = id;
        this.idProdotto = idProdotto;
        this.url = url;
        this.principale = principale;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdProdotto() { return idProdotto; }
    public void setIdProdotto(int idProdotto) { this.idProdotto = idProdotto; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public boolean isPrincipale() { return principale; }
    public void setPrincipale(boolean principale) { this.principale = principale; }
}
