package it.unisa.wondervault.bean;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/** Acquisto confermato, con righe, pagamento e spedizione. Importi derivati memorizzati. */
public class Ordine implements Serializable {

    private static final long serialVersionUID = 1L;

    private int numero;
    private int idUtente;
    private LocalDateTime dataOrdine;
    private StatoOrdine stato;
    private BigDecimal subtotale;
    private BigDecimal sconto;
    private BigDecimal costoSpedizione;
    private BigDecimal totale;
    private Integer idCodice;
    private String codiceSconto;

    private List<RigaOrdine> righe = new ArrayList<>();
    private Pagamento pagamento;
    private Spedizione spedizione;

    public Ordine() {
    }

    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }

    public int getIdUtente() { return idUtente; }
    public void setIdUtente(int idUtente) { this.idUtente = idUtente; }

    public LocalDateTime getDataOrdine() { return dataOrdine; }
    public void setDataOrdine(LocalDateTime dataOrdine) { this.dataOrdine = dataOrdine; }

    public StatoOrdine getStato() { return stato; }
    public void setStato(StatoOrdine stato) { this.stato = stato; }

    public BigDecimal getSubtotale() { return subtotale != null ? subtotale : BigDecimal.ZERO; }
    public void setSubtotale(BigDecimal subtotale) { this.subtotale = subtotale; }

    public BigDecimal getSconto() { return sconto != null ? sconto : BigDecimal.ZERO; }
    public void setSconto(BigDecimal sconto) { this.sconto = sconto; }

    public BigDecimal getCostoSpedizione() { return costoSpedizione != null ? costoSpedizione : BigDecimal.ZERO; }
    public void setCostoSpedizione(BigDecimal costoSpedizione) { this.costoSpedizione = costoSpedizione; }

    public BigDecimal getTotale() { return totale != null ? totale : BigDecimal.ZERO; }
    public void setTotale(BigDecimal totale) { this.totale = totale; }

    public Integer getIdCodice() { return idCodice; }
    public void setIdCodice(Integer idCodice) { this.idCodice = idCodice; }

    public String getCodiceSconto() { return codiceSconto; }
    public void setCodiceSconto(String codiceSconto) { this.codiceSconto = codiceSconto; }

    public List<RigaOrdine> getRighe() { return righe; }
    public void setRighe(List<RigaOrdine> righe) { this.righe = righe; }

    public Pagamento getPagamento() { return pagamento; }
    public void setPagamento(Pagamento pagamento) { this.pagamento = pagamento; }

    public Spedizione getSpedizione() { return spedizione; }
    public void setSpedizione(Spedizione spedizione) { this.spedizione = spedizione; }

    /** Riepilogo per lo storico: data, totale, stato. */
    public String riepilogo() {
        return dataOrdine + " - €" + totale + " - " + stato;
    }

    /** Data ordine formattata per la visualizzazione (dd/MM/yyyy HH:mm). */
    public String getDataOrdineFormatted() {
        if (dataOrdine == null) return "";
        return java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm").format(dataOrdine);
    }
}
