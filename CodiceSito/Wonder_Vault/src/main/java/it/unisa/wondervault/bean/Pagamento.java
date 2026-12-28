package it.unisa.wondervault.bean;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Dati del pagamento autorizzato e associato a un ordine. */
public class Pagamento implements Serializable {

    private static final long serialVersionUID = 1L;

    private int numeroOrdine;
    private String idTransazione;
    private BigDecimal importo;
    private String metodo;
    private LocalDateTime dataPagamento;

    public Pagamento() {
    }

    public int getNumeroOrdine() { return numeroOrdine; }
    public void setNumeroOrdine(int numeroOrdine) { this.numeroOrdine = numeroOrdine; }

    public String getIdTransazione() { return idTransazione; }
    public void setIdTransazione(String idTransazione) { this.idTransazione = idTransazione; }

    public BigDecimal getImporto() { return importo != null ? importo : BigDecimal.ZERO; }
    public void setImporto(BigDecimal importo) { this.importo = importo; }

    public String getMetodo() { return metodo; }
    public void setMetodo(String metodo) { this.metodo = metodo; }

    public LocalDateTime getDataPagamento() { return dataPagamento; }
    public void setDataPagamento(LocalDateTime dataPagamento) { this.dataPagamento = dataPagamento; }
}
