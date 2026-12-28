package it.unisa.wondervault.ordini;

import it.unisa.wondervault.bean.Carrello;
import it.unisa.wondervault.bean.Cliente;
import it.unisa.wondervault.bean.CodiceSconto;
import it.unisa.wondervault.bean.Prodotto;
import it.unisa.wondervault.bean.RigaCarrello;
import it.unisa.wondervault.catalogo.GestioneCatalogo;
import it.unisa.wondervault.eccezioni.WonderVaultException.*;
import it.unisa.wondervault.inventario.GestioneInventario;
import it.unisa.wondervault.persistenza.CodiceScontoDAO;
import it.unisa.wondervault.bean.Formati;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Realizzazione di GestioneCarrello. Il Carrello è in sessione; le operazioni
 * che lo modificano sono sincronizzate sull'oggetto Carrello.
 */
public class GestioneCarrelloImpl implements GestioneCarrello {

    /** Soglia spedizione gratuita (configurabile, valore iniziale 50.00 €). */
    private static final BigDecimal SOGLIA_GRATUITA = new BigDecimal("50.00");
    /** Costo spedizione (configurabile, valore iniziale 5.90 €). */
    private static final BigDecimal COSTO_SPEDIZIONE = new BigDecimal("5.90");

    private final GestioneCatalogo catalogo;
    private final GestioneInventario inventario;

    public GestioneCarrelloImpl(GestioneCatalogo catalogo, GestioneInventario inventario) {
        this.catalogo = catalogo;
        this.inventario = inventario;
    }

    @Override
    public int aggiungiProdotto(Carrello carrello, int idProdotto, int quantita)
            throws DatiNonValidiException, RisorsaNonTrovataException,
            ProdottoNonDisponibileException, StockInsufficientException {
        if (!Formati.quantitaCarrelloValida(quantita)) {
            throw new DatiNonValidiException(java.util.Collections.singletonList("quantita"),
                    "La quantità deve essere >= 1");
        }
        Prodotto p;
        try {
            p = catalogo.dettaglioProdotto(idProdotto);
        } catch (RisorsaNonTrovataException e) {
            throw new RisorsaNonTrovataException("Prodotto non trovato: id=" + idProdotto);
        }
        if (!p.isAttivo()) {
            throw new ProdottoNonDisponibileException("Prodotto disattivato: " + p.getTitolo());
        }
        int giaNelCarrello = carrello.quantitaDi(idProdotto);
        int totaleRichiesto = giaNelCarrello + quantita;
        int disponibili = p.getQuantitaDisponibile();
        if (totaleRichiesto > disponibili) {
            throw new StockInsufficientException(
                "Disponibilità massima " + disponibili + " per " + p.getTitolo(),
                idProdotto, disponibili);
        }
        synchronized (carrello) {
            RigaCarrello riga = new RigaCarrello(p, quantita);
            if (carrello.getRiga(idProdotto) != null) {
                RigaCarrello esistente = carrello.getRiga(idProdotto);
                esistente.setQuantita(esistente.getQuantita() + quantita);
            } else {
                carrello.putRiga(idProdotto, riga);
            }
        }
        return carrello.size();
    }

    @Override
    public void rimuoviProdotto(Carrello carrello, int idProdotto)
            throws RisorsaNonTrovataException {
        synchronized (carrello) {
            if (carrello.getRiga(idProdotto) == null) {
                throw new RisorsaNonTrovataException("Prodotto non presente nel carrello: id=" + idProdotto);
            }
            carrello.removeRiga(idProdotto);
        }
    }

    @Override
    public void applicaCodiceSconto(Carrello carrello, Cliente cliente, String codice)
            throws CarrelloVuotoException, CodiceScontoNonValidoException {
        if (cliente == null) {
            throw new CodiceScontoNonValidoException("Autenticazione richiesta per applicare un codice sconto");
        }
        if (carrello.isEmpty()) {
            throw new CarrelloVuotoException("Il carrello è vuoto");
        }
        String cod = codice == null ? "" : codice.trim().toUpperCase();
        if (!Formati.codiceScontoValido(cod)) {
            throw new CodiceScontoNonValidoException("Codice sconto non valido");
        }
        CodiceSconto cs;
        try {
            cs = new CodiceScontoDAO().trovaPerCodice(cod);
        } catch (Exception e) {
            throw new CodiceScontoNonValidoException("Codice sconto non valido");
        }
        if (cs == null || !cs.isValido()) {
            throw new CodiceScontoNonValidoException("Codice sconto inesistente, scaduto o non attivo");
        }
        synchronized (carrello) {
            carrello.setCodice(cs);
        }
    }

    @Override
    public BigDecimal calcolaSubtotale(Carrello carrello) {
        return carrello.calcolaSubtotale();
    }

    @Override
    public BigDecimal calcolaSpedizione(Carrello carrello) {
        if (carrello == null || carrello.isEmpty()) {
            return BigDecimal.ZERO;
        }
        BigDecimal subtotale = carrello.calcolaSubtotale();
        if (subtotale.compareTo(SOGLIA_GRATUITA) >= 0) {
            return BigDecimal.ZERO;
        }
        return COSTO_SPEDIZIONE;
    }

    @Override
    public BigDecimal calcolaSconto(Carrello carrello) {
        if (carrello == null || !carrello.hasCodice() || carrello.getCodice() == null) {
            return BigDecimal.ZERO;
        }
        CodiceSconto cs = carrello.getCodice();
        BigDecimal subtotale = carrello.calcolaSubtotale();
        if (cs.getTipo() != null && cs.getTipo().name().equals("PERCENTUALE")) {
            BigDecimal sconto = subtotale.multiply(cs.getValore()).divide(new BigDecimal(100), 2, RoundingMode.HALF_UP);
            if (sconto.compareTo(subtotale) > 0) sconto = subtotale;
            return sconto;
        } else {
            // FISSO: non superiore al subtotale
            if (cs.getValore().compareTo(subtotale) > 0) return subtotale;
            return cs.getValore();
        }
    }

    @Override
    public BigDecimal calcolaTotale(Carrello carrello) {
        return carrello.calcolaSubtotale()
            .subtract(calcolaSconto(carrello))
            .add(calcolaSpedizione(carrello))
            .setScale(2, RoundingMode.HALF_UP);
    }
}
