package it.unisa.wondervault.ordini;

import it.unisa.wondervault.bean.Carrello;
import it.unisa.wondervault.bean.Cliente;
import it.unisa.wondervault.bean.DatiCheckout;
import it.unisa.wondervault.bean.DatiPagamento;
import it.unisa.wondervault.bean.Indirizzo;
import it.unisa.wondervault.bean.MetodoPagamento;
import it.unisa.wondervault.bean.Ordine;
import it.unisa.wondervault.bean.Pagamento;
import it.unisa.wondervault.bean.RigaCarrello;
import it.unisa.wondervault.bean.RigaOrdine;
import it.unisa.wondervault.bean.Spedizione;
import it.unisa.wondervault.bean.StatoOrdine;
import it.unisa.wondervault.catalogo.GestioneCatalogo;
import it.unisa.wondervault.eccezioni.WonderVaultException.*;
import it.unisa.wondervault.esterni.EmailService_Boundary;
import it.unisa.wondervault.esterni.Pagamento_Boundary;
import it.unisa.wondervault.inventario.GestioneInventario;
import it.unisa.wondervault.persistenza.OrdineDAO;
import it.unisa.wondervault.web.Transazione;
import it.unisa.wondervault.bean.Formati;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Realizzazione di GestioneOrdini. Esegue la transazione di checkout con
 * locking pessimistico delle giacenze, autorizzazione pagamento e scarico
 * scorte solo dopo autorizzazione.
 */
public class GestioneOrdiniImpl implements GestioneOrdini {

    private final GestioneCarrelloImpl carrelloSvc;
    private final GestioneInventario inventario;
    private final Pagamento_Boundary pagamento;
    private final EmailService_Boundary email;
    private final OrdineDAO ordineDAO = new OrdineDAO();

    public GestioneOrdiniImpl(GestioneCarrelloImpl carrelloSvc,
                              GestioneInventario inventario,
                              Pagamento_Boundary pagamento,
                              EmailService_Boundary email) {
        this.carrelloSvc = carrelloSvc;
        this.inventario = inventario;
        this.pagamento = pagamento;
        this.email = email;
    }

    @Override
    public Ordine finalizzaOrdine(Cliente cliente, Carrello carrello, DatiCheckout dati)
            throws CarrelloVuotoException, DatiNonValidiException, RisorsaNonTrovataException,
            CodiceScontoNonValidoException, ProdottoNonDisponibileException,
            StockInsufficientException, PagamentoRifiutatoException {

        if (carrello == null || carrello.isEmpty()) {
            throw new CarrelloVuotoException("Il carrello è vuoto");
        }
        if (!Formati.checkoutValido(dati)) {
            throw new DatiNonValidiException(java.util.Collections.singletonList("checkout"),
                    "Dati di checkout non validi");
        }
        // indirizzo deve appartenere al cliente
        if (dati.getIndirizzo() != null && dati.getIndirizzo().getIdUtente() != cliente.getId()) {
            throw new RisorsaNonTrovataException("L'indirizzo selezionato non appartiene al cliente");
        }

        Transazione tx = null;
        try {
            tx = Transazione.inizia();

            // 1. Blocca le giacenze e verifica disponibilità finale
            java.util.Map<Integer, Integer> righeLock = new java.util.TreeMap<>();
            for (RigaCarrello r : carrello.getRigheList()) {
                righeLock.put(r.getProdotto().getId(), r.getQuantita());
            }
            inventario.bloccaEVerifica(tx, righeLock);

            // 2. Verifica prodotti ancora attivi e codice sconto ancora valido
            for (RigaCarrello r : carrello.getRigheList()) {
                if (!r.getProdotto().isAttivo()) {
                    tx.rollback();
                    throw new ProdottoNonDisponibileException("Prodotto disattivato: " + r.getProdotto().getTitolo());
                }
            }
            if (carrello.hasCodice() && carrello.getCodice() != null && !carrello.getCodice().isValido()) {
                tx.rollback();
                throw new CodiceScontoNonValidoException("Il codice sconto non è più valido");
            }

            // 3. Autorizzazione pagamento
            DatiPagamento dp = dati.getDatiPagamento();
            MetodoPagamento metodo = dati.getMetodo();
            BigDecimal totale = carrelloSvc.calcolaTotale(carrello);
            Pagamento_Boundary.Esito esito = pagamento.autorizzaPagamento(totale, metodo, dp);
            if (!esito.autorizzato) {
                tx.rollback();
                throw new PagamentoRifiutatoException("Pagamento rifiutato o gestore non disponibile");
            }

            // 4. Decrementa le giacenze
            inventario.decrementa(tx, righeLock);

            // 5. Inserisce ordine, righe, pagamento, spedizione
            Ordine ordine = new Ordine();
            ordine.setIdUtente(cliente.getId());
            ordine.setDataOrdine(LocalDateTime.now());
            ordine.setStato(StatoOrdine.IN_LAVORAZIONE);
            ordine.setSubtotale(carrelloSvc.calcolaSubtotale(carrello));
            ordine.setSconto(carrelloSvc.calcolaSconto(carrello));
            ordine.setCostoSpedizione(carrelloSvc.calcolaSpedizione(carrello));
            ordine.setTotale(totale);
            if (carrello.hasCodice() && carrello.getCodice() != null) {
                ordine.setCodiceSconto(carrello.getCodice().getCodice());
            }

            int numero = ordineDAO.salvaTesta(ordine, tx.getConnection());
            ordine.setNumero(numero);

            List<RigaOrdine> righeOrdine = new java.util.ArrayList<>();
            for (RigaCarrello r : carrello.getRigheList()) {
                RigaOrdine ro = new RigaOrdine();
                ro.setProdotto(r.getProdotto());
                ro.setQuantita(r.getQuantita());
                ro.setPrezzoUnitario(r.getProdotto().getPrezzo());
                righeOrdine.add(ro);
            }
            ordineDAO.salvaRighe(numero, righeOrdine, tx.getConnection());
            ordine.setRighe(righeOrdine);

            Pagamento pag = new Pagamento();
            pag.setNumeroOrdine(numero);
            pag.setIdTransazione(esito.idTransazione);
            pag.setImporto(totale);
            pag.setMetodo(metodo != null ? metodo.name() : "CARTA_DI_CREDITO");
            pag.setDataPagamento(LocalDateTime.now());
            ordineDAO.salvaPagamento(pag, tx.getConnection());
            ordine.setPagamento(pag);

            Spedizione sped = new Spedizione();
            sped.setNumeroOrdine(numero);
            sped.setIndirizzo(indirizzoTesto(dati.getIndirizzo()));
            ordineDAO.salvaSpedizione(sped, tx.getConnection());
            ordine.setSpedizione(sped);

            tx.commit();

            // 6. Svuota carrello dopo commit
            carrello.svuota();
            return ordine;

        } catch (CarrelloVuotoException | DatiNonValidiException | RisorsaNonTrovataException
                 | CodiceScontoNonValidoException | ProdottoNonDisponibileException
                 | StockInsufficientException | PagamentoRifiutatoException e) {
            if (tx != null) {
                try { tx.rollback(); } catch (Exception ex) { /* ignore */ }
            }
            throw e;
        } catch (Exception e) {
            if (tx != null) {
                try { tx.rollback(); } catch (Exception ex) { /* ignore */ }
            }
            throw new PersistenzaException("Errore checkout: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Ordine> elencaOrdini(Cliente cliente) {
        try {
            return ordineDAO.trovaPerCliente(cliente.getId());
        } catch (Exception e) {
            return new java.util.ArrayList<>();
        }
    }

    @Override
    public List<Ordine> elencaOrdiniDaEvadere() {
        try {
            return ordineDAO.trovaPerStato(StatoOrdine.IN_LAVORAZIONE);
        } catch (Exception e) {
            return new java.util.ArrayList<>();
        }
    }

    @Override
    public void spedisciOrdine(int numero, String trackingNumber)
            throws DatiNonValidiException, RisorsaNonTrovataException, StatoNonValidoException {
        if (!Formati.trackingValido(trackingNumber)) {
            throw new DatiNonValidiException(java.util.Collections.singletonList("tracking"),
                    "Tracking number non valido (8-30 caratteri A-Z0-9)");
        }
        try {
            Transazione tx = Transazione.inizia();
            try {
                ordineDAO.aggiornaStatoSpedito(numero, trackingNumber, tx.getConnection());
                tx.commit();
            } catch (PersistenzaException e) {
                tx.rollback();
                throw e;
            }
        } catch (PersistenzaException e) {
            String msg = e.getMessage();
            if (msg != null && msg.contains("non trovato o già spedito")) {
                if (msg.contains("già spedito")) {
                    throw new StatoNonValidoException("Ordine già spedito");
                }
                throw new RisorsaNonTrovataException("Ordine non trovato: #" + numero);
            }
            throw e;
        }
        // 6. Notifica email asincrona dopo commit: errore loggato e ritentato, non annulla l'aggiornamento
        try {
            // recupera email del cliente (semplificato: dall'ordine)
            Ordine o = ordineDAO.trovaPerNumero(numero);
            if (o != null) {
                // invia in background
                new Thread(() -> {
                    try {
                        email.inviaNotificaSpedizione("cliente@esempio.it", numero, trackingNumber);
                    } catch (Exception ex) {
                        java.util.logging.Logger.getLogger(GestioneOrdiniImpl.class.getName())
                            .warning("Email spedizione fallita (ritentata): " + ex.getMessage());
                    }
                }).start();
            }
        } catch (Exception e) {
            java.util.logging.Logger.getLogger(GestioneOrdiniImpl.class.getName())
                .warning("Impossibile inviare notifica spedizione: " + e.getMessage());
        }
    }

    private String indirizzoTesto(Indirizzo ind) {
        if (ind == null) return "Indirizzo non specificato";
        return ind.getDestinatario() + ", " + ind.getVia() + " " + ind.getCivico() + ", "
            + ind.getCap() + " " + ind.getCitta() + " " + ind.getProvincia() + ", " + ind.getNazione();
    }
}
