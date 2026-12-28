package it.unisa.wondervault.bean;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Codice promozionale, percentuale o a importo fisso, con data di scadenza (UC-8). */
public class CodiceSconto {

    private Integer id;
    private String codice;
    private TipoSconto tipo;
    private BigDecimal valore;
    private LocalDate dataScadenza;
    private boolean attivo;

    public CodiceSconto() {
    }

    public CodiceSconto(Integer id, String codice, TipoSconto tipo, BigDecimal valore,
                        LocalDate dataScadenza, boolean attivo) {
        this.id = id;
        this.codice = codice;
        this.tipo = tipo;
        this.valore = valore;
        this.dataScadenza = dataScadenza;
        this.attivo = attivo;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getCodice() { return codice; }
    public void setCodice(String codice) { this.codice = codice; }

    public TipoSconto getTipo() { return tipo; }
    public void setTipo(TipoSconto tipo) { this.tipo = tipo; }

    public BigDecimal getValore() { return valore; }
    public void setValore(BigDecimal valore) { this.valore = valore; }

    public LocalDate getDataScadenza() { return dataScadenza; }
    public void setDataScadenza(LocalDate dataScadenza) { this.dataScadenza = dataScadenza; }

    public boolean isAttivo() { return attivo; }
    public void setAttivo(boolean attivo) { this.attivo = attivo; }

    /** Vero se il codice è attivo e non scaduto (la scadenza è l'ultimo giorno valido). */
    public boolean isValido() {
        return attivo && (dataScadenza == null || !dataScadenza.isBefore(java.time.LocalDate.now()));
    }

    @Override
    public String toString() { return codice; }
}
