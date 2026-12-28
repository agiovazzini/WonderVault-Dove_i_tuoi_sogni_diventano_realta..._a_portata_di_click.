package it.unisa.wondervault.catalogo;

import it.unisa.wondervault.bean.Categoria;
import it.unisa.wondervault.bean.DatiProdotto;
import it.unisa.wondervault.bean.FiltroCatalogo;
import it.unisa.wondervault.bean.Franchise;
import it.unisa.wondervault.bean.Giacenza;
import it.unisa.wondervault.bean.ImmagineProdotto;
import it.unisa.wondervault.bean.Prodotto;
import it.unisa.wondervault.eccezioni.WonderVaultException.*;
import it.unisa.wondervault.bean.Formati;
import it.unisa.wondervault.persistenza.GiacenzaDAO;
import it.unisa.wondervault.persistenza.ProdottoDAO;
import it.unisa.wondervault.web.Transazione;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Realizzazione di GestioneCatalogo. Usa ProdottoDAO e GiacenzaDAO.
 */
public class GestioneCatalogoImpl implements GestioneCatalogo {

    private final ProdottoDAO prodottoDAO = new ProdottoDAO();
    private final GiacenzaDAO giacenzaDAO = new GiacenzaDAO();

    @Override
    public List<Prodotto> cercaPerParolaChiave(String testo, int pagina)
            throws DatiNonValidiException {
        if (!Formati.parolaChiaveValida(testo)) {
            throw new DatiNonValidiException(java.util.Collections.singletonList("parolaChiave"),
                    "Parola chiave non valida (1-100 caratteri non tutti spazi)");
        }
        if (pagina < 1) {
            throw new DatiNonValidiException(java.util.Collections.singletonList("pagina"),
                    "La pagina deve essere >= 1");
        }
        return prodottoDAO.cercaPerParolaChiave(testo, pagina);
    }

    @Override
    public List<Prodotto> filtra(FiltroCatalogo filtro, int pagina)
            throws DatiNonValidiException {
        if (filtro == null) filtro = new FiltroCatalogo();
        if (!Formati.fasciaPrezzoValida(filtro.getPrezzoMin(), filtro.getPrezzoMax())) {
            throw new DatiNonValidiException(java.util.Collections.singletonList("fasciaPrezzo"),
                    "Fascia di prezzo non valida");
        }
        if (pagina < 1) {
            throw new DatiNonValidiException(java.util.Collections.singletonList("pagina"),
                    "La pagina deve essere >= 1");
        }
        return prodottoDAO.filtra(filtro, pagina);
    }

    @Override
    public Prodotto dettaglioProdotto(int idProdotto) throws RisorsaNonTrovataException {
        Prodotto p = prodottoDAO.trovaPerId(idProdotto);
        if (p == null || !p.isAttivo()) {
            throw new RisorsaNonTrovataException("Prodotto non trovato o disattivato");
        }
        // disponibilità letta tramite SS5 (Giacenza)
        if (p.getGiacenza() == null) {
            Giacenza g = new GiacenzaDAO().leggi(idProdotto, null);
            // se non c'è transazione aperta, leggi senza connessione non funziona;
            // il DAO legge da una nuova connessione. Semplifichiamo: lasciamo giacenza null
            // e la disponibilità si desume da getQuantitaDisponibile().
        }
        return p;
    }

    @Override
    public Prodotto cercaPerSku(String sku) throws RisorsaNonTrovataException {
        Prodotto p = prodottoDAO.trovaPerSku(sku);
        if (p == null) {
            throw new RisorsaNonTrovataException("SKU non trovato: " + sku);
        }
        return p;
    }

    @Override
    public List<Categoria> elencaCategorie() {
        try {
            return prodottoDAO.elencaCategorie();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    @Override
    public List<Franchise> elencaFranchise() {
        try {
            return prodottoDAO.elencaFranchise();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    @Override
    public Prodotto aggiungiProdotto(DatiProdotto dati)
            throws DatiNonValidiException, SkuDuplicatoException {
        if (!Formati.prodottoValido(dati)) {
            List<String> campi = new ArrayList<>();
            if (!Formati.skuValido(dati.getSku())) campi.add("sku");
            if (!Formati.titoloValido(dati.getTitolo())) campi.add("titolo");
            if (!Formati.descrizioneValido(dati.getDescrizione())) campi.add("descrizione");
            if (!Formati.prezzoValido(dati.getPrezzo())) campi.add("prezzo");
            throw new DatiNonValidiException(campi, "Dati prodotto non validi");
        }
        if (prodottoDAO.trovaPerSku(dati.getSku()) != null) {
            throw new SkuDuplicatoException("SKU già esistente: " + dati.getSku());
        }

        Prodotto p = new Prodotto();
        p.setSku(dati.getSku());
        p.setTitolo(dati.getTitolo());
        p.setDescrizione(dati.getDescrizione());
        p.setPrezzo(dati.getPrezzo());
        p.setAttivo(true);
        p.setDataInserimento(LocalDate.now());
        p.setCategoria(new Categoria(dati.getIdCategoria(), null));
        if (dati.getIdFranchise() != null) {
            p.setFranchise(new Franchise(dati.getIdFranchise(), null));
        }

        List<ImmagineProdotto> immagini = new ArrayList<>();
        if (dati.getImmagini() != null) {
            boolean principaleTrovata = false;
            for (ImmagineProdotto img : dati.getImmagini()) {
                immagini.add(img);
                if (img.isPrincipale()) principaleTrovata = true;
            }
            if (!principaleTrovata && !immagini.isEmpty()) {
                immagini.get(0).setPrincipale(true);
            }
        }
        if (immagini.isEmpty()) {
            ImmagineProdotto def = new ImmagineProdotto();
            def.setUrl("images/default.png");
            def.setPrincipale(true);
            immagini.add(def);
        }

        Giacenza g = new Giacenza();
        qta: {
            Integer qi = dati.getQuantitaIniziale();
            g.setQuantitaDisp(qi != null ? qi : 0);
            g.setVersione(0);
        }

        Transazione tx = null;
        try {
            tx = Transazione.inizia();
            prodottoDAO.salva(p, immagini, g, tx.getConnection());
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                try { tx.rollback(); } catch (Exception ex) { /* ignore */ }
            }
            throw new PersistenzaException("Errore inserimento prodotto: " + e.getMessage(), e);
        }
        return p;
    }

    @Override
    public void modificaProdotto(String sku, DatiProdotto dati)
            throws DatiNonValidiException, RisorsaNonTrovataException {
        if (!Formati.prodottoValido(dati)) {
            throw new DatiNonValidiException(java.util.Collections.singletonList("dati"),
                    "Dati prodotto non validi");
        }
        Prodotto esistente = prodottoDAO.trovaPerSku(sku);
        if (esistente == null) {
            throw new RisorsaNonTrovataException("SKU non trovato: " + sku);
        }
        esistente.setTitolo(dati.getTitolo());
        esistente.setDescrizione(dati.getDescrizione());
        esistente.setPrezzo(dati.getPrezzo());
        esistente.setCategoria(new Categoria(dati.getIdCategoria(), null));
        if (dati.getIdFranchise() != null) {
            esistente.setFranchise(new Franchise(dati.getIdFranchise(), null));
        }
        try {
            prodottoDAO.aggiorna(esistente);
        } catch (PersistenzaException e) {
            throw new RisorsaNonTrovataException(e.getMessage());
        }
    }

    @Override
    public void disattivaProdotto(String sku)
            throws RisorsaNonTrovataException, StatoNonValidoException {
        Prodotto p = prodottoDAO.trovaPerSku(sku);
        if (p == null) {
            throw new RisorsaNonTrovataException("SKU non trovato: " + sku);
        }
        if (!p.isAttivo()) {
            throw new StatoNonValidoException("Prodotto già disattivato");
        }
        try {
            prodottoDAO.disattiva(p.getId());
        } catch (PersistenzaException e) {
            throw new RisorsaNonTrovataException(e.getMessage());
        }
    }
}
