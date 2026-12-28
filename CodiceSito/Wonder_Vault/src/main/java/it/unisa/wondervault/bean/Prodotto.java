package it.unisa.wondervault.bean;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/** Articolo in vendita identificato da SKU. Contiene testo (titolo o descrizione) per ricerca. */
public class Prodotto implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String sku;
    private String titolo;
    private String descrizione;
    private BigDecimal prezzo;
    private boolean attivo;
    private LocalDate dataInserimento;
    private Categoria categoria;
    private Franchise franchise;
    private Giacenza giacenza;
    private List<ImmagineProdotto> immagini;

    public Prodotto() {
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }

    public String getTitolo() { return titolo; }
    public void setTitolo(String titolo) { this.titolo = titolo; }

    public String getDescrizione() { return descrizione; }
    public void setDescrizione(String descrizione) { this.descrizione = descrizione; }

    public BigDecimal getPrezzo() { return prezzo; }
    public void setPrezzo(BigDecimal prezzo) { this.prezzo = prezzo; }

    public boolean isAttivo() { return attivo; }
    public void setAttivo(boolean attivo) { this.attivo = attivo; }

    public LocalDate getDataInserimento() { return dataInserimento; }
    public void setDataInserimento(LocalDate dataInserimento) { this.dataInserimento = dataInserimento; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }

    public Franchise getFranchise() { return franchise; }
    public void setFranchise(Franchise franchise) { this.franchise = franchise; }

    public Giacenza getGiacenza() { return giacenza; }
    public void setGiacenza(Giacenza giacenza) { this.giacenza = giacenza; }

    public List<ImmagineProdotto> getImmagini() { return immagini; }
    public void setImmagini(List<ImmagineProdotto> immagini) { this.immagini = immagini; }

    /** URL dell'immagine principale, o default se assente. */
    public String getImmaginePrincipaleUrl() {
        if (immagini != null) {
            for (ImmagineProdotto img : immagini) {
                if (img.isPrincipale()) {
                    return img.getUrl();
                }
            }
        }
        return "images/default.png";
    }

    /** Vero se titolo o descrizione contengono il testo (case-insensitive). */
    public boolean contiene(String testo) {
        if (testo == null || testo.isEmpty()) {
            return false;
        }
        String t = testo.toLowerCase();
        String titoloL = (titolo != null ? titolo : "").toLowerCase();
        String descL = (descrizione != null ? descrizione : "").toLowerCase();
        return titoloL.contains(t) || descL.contains(t);
    }

    public int getQuantitaDisponibile() {
        return giacenza != null ? giacenza.getQuantitaDisp() : 0;
    }

    @Override
    public String toString() {
        return "Prodotto[id=" + id + ", sku=" + sku + ", titolo=" + titolo + ", prezzo=" + prezzo + "]";
    }
}
