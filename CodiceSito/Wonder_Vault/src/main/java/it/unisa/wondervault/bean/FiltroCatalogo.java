package it.unisa.wondervault.bean;

import java.math.BigDecimal;

/** Filtro catalogo: categoria, franchise e fascia di prezzo, combinati in AND (UC-5). */
public class FiltroCatalogo {

    private Integer idCategoria;
    private Integer idFranchise;
    private BigDecimal prezzoMin;
    private BigDecimal prezzoMax;

    public FiltroCatalogo() {
    }

    public FiltroCatalogo(Integer idCategoria, Integer idFranchise, BigDecimal prezzoMin, BigDecimal prezzoMax) {
        this.idCategoria = idCategoria;
        this.idFranchise = idFranchise;
        this.prezzoMin = prezzoMin;
        this.prezzoMax = prezzoMax;
    }

    public Integer getIdCategoria() { return idCategoria; }
    public void setIdCategoria(Integer idCategoria) { this.idCategoria = idCategoria; }

    public Integer getIdFranchise() { return idFranchise; }
    public void setIdFranchise(Integer idFranchise) { this.idFranchise = idFranchise; }

    public BigDecimal getPrezzoMin() { return prezzoMin; }
    public void setPrezzoMin(BigDecimal prezzoMin) { this.prezzoMin = prezzoMin; }

    public BigDecimal getPrezzoMax() { return prezzoMax; }
    public void setPrezzoMax(BigDecimal prezzoMax) { this.prezzoMax = prezzoMax; }

    public boolean haCategoria() { return idCategoria != null; }
    public boolean haFranchise() { return idFranchise != null; }
    public boolean haPrezzoMin() { return prezzoMin != null; }
    public boolean haPrezzoMax() { return prezzoMax != null; }
}
