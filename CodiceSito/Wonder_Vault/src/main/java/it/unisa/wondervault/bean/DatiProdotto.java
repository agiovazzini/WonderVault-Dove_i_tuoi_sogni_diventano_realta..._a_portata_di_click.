package it.unisa.wondervault.bean;

import java.math.BigDecimal;
import java.util.List;

/** Dati di input per inserimento/modifica prodotto (UC-11, UC-12). */
public class DatiProdotto {

    private String sku;
    private String titolo;
    private String descrizione;
    private BigDecimal prezzo;
    private Integer idCategoria;
    private Integer idFranchise;
    private Integer quantitaIniziale;
    private List<ImmagineProdotto> immagini;

    public DatiProdotto() {
    }

    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }

    public String getTitolo() { return titolo; }
    public void setTitolo(String titolo) { this.titolo = titolo; }

    public String getDescrizione() { return descrizione; }
    public void setDescrizione(String descrizione) { this.descrizione = descrizione; }

    public BigDecimal getPrezzo() { return prezzo; }
    public void setPrezzo(BigDecimal prezzo) { this.prezzo = prezzo; }

    public Integer getIdCategoria() { return idCategoria; }
    public void setIdCategoria(Integer idCategoria) { this.idCategoria = idCategoria; }

    public Integer getIdFranchise() { return idFranchise; }
    public void setIdFranchise(Integer idFranchise) { this.idFranchise = idFranchise; }

    public Integer getQuantitaIniziale() { return quantitaIniziale; }
    public void setQuantitaIniziale(Integer quantitaIniziale) { this.quantitaIniziale = quantitaIniziale; }

    public List<ImmagineProdotto> getImmagini() { return immagini; }
    public void setImmagini(List<ImmagineProdotto> immagini) { this.immagini = immagini; }
}
