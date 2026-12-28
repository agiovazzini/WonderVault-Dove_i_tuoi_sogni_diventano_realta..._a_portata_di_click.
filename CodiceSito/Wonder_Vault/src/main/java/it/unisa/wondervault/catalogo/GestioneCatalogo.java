package it.unisa.wondervault.catalogo;

import it.unisa.wondervault.bean.Categoria;
import it.unisa.wondervault.bean.DatiProdotto;
import it.unisa.wondervault.bean.FiltroCatalogo;
import it.unisa.wondervault.bean.Franchise;
import it.unisa.wondervault.bean.Prodotto;
import it.unisa.wondervault.eccezioni.WonderVaultException.*;

import java.util.List;

/**
 * Facade SS4 Gestione Catalogo: ricerca, filtri, dettaglio, inserimento,
 * modifica e disattivazione prodotti - UC-4, UC-5, UC-6, UC-11, UC-12, UC-13.
 */
public interface GestioneCatalogo {

    List<Prodotto> cercaPerParolaChiave(String testo, int pagina)
            throws DatiNonValidiException;

    List<Prodotto> filtra(FiltroCatalogo filtro, int pagina)
            throws DatiNonValidiException;

    Prodotto dettaglioProdotto(int idProdotto)
            throws RisorsaNonTrovataException;

    Prodotto cercaPerSku(String sku)
            throws RisorsaNonTrovataException;

    List<Categoria> elencaCategorie();

    List<Franchise> elencaFranchise();

    Prodotto aggiungiProdotto(DatiProdotto dati)
            throws DatiNonValidiException, SkuDuplicatoException;

    void modificaProdotto(String sku, DatiProdotto dati)
            throws DatiNonValidiException, RisorsaNonTrovataException;

    void disattivaProdotto(String sku)
            throws RisorsaNonTrovataException, StatoNonValidoException;
}
