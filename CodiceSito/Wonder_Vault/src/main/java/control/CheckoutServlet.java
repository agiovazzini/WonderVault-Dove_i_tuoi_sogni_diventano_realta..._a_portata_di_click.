package control;

import it.unisa.wondervault.bean.Carrello;
import it.unisa.wondervault.bean.Cliente;
import it.unisa.wondervault.bean.DatiCheckout;
import it.unisa.wondervault.bean.DatiPagamento;
import it.unisa.wondervault.bean.Indirizzo;
import it.unisa.wondervault.bean.MetodoPagamento;
import it.unisa.wondervault.bean.Utente;
import it.unisa.wondervault.bean.Ruolo;
import it.unisa.wondervault.catalogo.GestioneCatalogo;
import it.unisa.wondervault.catalogo.GestioneCatalogoImpl;
import it.unisa.wondervault.ordini.GestioneCarrello;
import it.unisa.wondervault.ordini.GestioneCarrelloImpl;
import it.unisa.wondervault.inventario.GestioneInventario;
import it.unisa.wondervault.inventario.GestioneInventarioImpl;
import it.unisa.wondervault.ordini.GestioneOrdini;
import it.unisa.wondervault.ordini.GestioneOrdiniImpl;
import it.unisa.wondervault.esterni.Pagamento_Boundary;
import it.unisa.wondervault.esterni.EmailService_Boundary;
import it.unisa.wondervault.utenti.GestioneUtenti;
import it.unisa.wondervault.utenti.GestioneUtentiImpl;
import it.unisa.wondervault.eccezioni.WonderVaultException.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private GestioneOrdini gestioneOrdini;
    private final GestioneUtenti gestioneUtenti = new GestioneUtentiImpl();

    @Override
    public void init() throws ServletException {
        Pagamento_Boundary pagamento = (Pagamento_Boundary) getServletContext().getAttribute("pagamentoBoundary");
        EmailService_Boundary email = (EmailService_Boundary) getServletContext().getAttribute("emailService");
        if (pagamento == null) pagamento = new it.unisa.wondervault.esterni.PagamentoSimulato();
        if (email == null) email = new it.unisa.wondervault.esterni.EmailServiceSimulato();
        GestioneCatalogo catalogo = new GestioneCatalogoImpl();
        GestioneInventario inventario = new GestioneInventarioImpl();
        GestioneCarrello carrelloSvc = new GestioneCarrelloImpl(catalogo, inventario);
        this.gestioneOrdini = new GestioneOrdiniImpl(
            (GestioneCarrelloImpl) carrelloSvc, inventario, pagamento, email);
    }

    private GestioneOrdini getGestioneOrdini() {
        if (gestioneOrdini == null) {
            GestioneCatalogo catalogo = new GestioneCatalogoImpl();
            GestioneInventario inventario = new GestioneInventarioImpl();
            GestioneCarrello carrelloSvc = new GestioneCarrelloImpl(catalogo, inventario);
            Pagamento_Boundary pagamento = (Pagamento_Boundary) getServletContext().getAttribute("pagamentoBoundary");
            EmailService_Boundary email = (EmailService_Boundary) getServletContext().getAttribute("emailService");
            if (pagamento == null) pagamento = new it.unisa.wondervault.esterni.PagamentoSimulato();
            if (email == null) email = new it.unisa.wondervault.esterni.EmailServiceSimulato();
            gestioneOrdini = new GestioneOrdiniImpl(
                (GestioneCarrelloImpl) carrelloSvc, inventario, pagamento, email);
        }
        return gestioneOrdini;
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Utente utente = (session != null) ? (Utente) session.getAttribute("utenteLoggato") : null;
        if (utente == null || utente.getRuolo() != Ruolo.CLIENTE) {
            request.setAttribute("erroreLogin", "Devi effettuare l'accesso per completare l'acquisto!");
            request.getRequestDispatcher("/WEB-INF/view/login.jsp").forward(request, response);
            return;
        }

        Carrello carrello = (Carrello) session.getAttribute("carrello");
        if (carrello == null || carrello.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/carrello");
            return;
        }

        try {
            List<Indirizzo> indirizzi = gestioneUtenti.elencaIndirizzi(utente.getId());
            request.setAttribute("indirizzi", indirizzi);
        } catch (Exception e) {
            request.setAttribute("indirizzi", java.util.Collections.emptyList());
        }

        GestioneCatalogo catalogo = new GestioneCatalogoImpl();
        GestioneInventario inventario = new GestioneInventarioImpl();
        GestioneCarrello cs = new GestioneCarrelloImpl(catalogo, inventario);
        request.setAttribute("subtotale", cs.calcolaSubtotale(carrello));
        request.setAttribute("spedizione", cs.calcolaSpedizione(carrello));
        request.setAttribute("totale", cs.calcolaTotale(carrello));

        request.getRequestDispatcher("/WEB-INF/view/checkout.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Utente utente = (session != null) ? (Utente) session.getAttribute("utenteLoggato") : null;
        Carrello carrello = (session != null) ? (Carrello) session.getAttribute("carrello") : null;
        if (utente == null || utente.getRuolo() != Ruolo.CLIENTE
                || carrello == null || carrello.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }

        String idIndirizzoStr = request.getParameter("idIndirizzo");
        String metodoStr = request.getParameter("metodoPagamento");
        String numeroCarta = request.getParameter("numeroCarta");
        String intestatario = request.getParameter("intestatario");
        String scadenza = request.getParameter("scadenza");
        String cvv = request.getParameter("cvv");

        Indirizzo indirizzo = null;
        if (idIndirizzoStr != null && !idIndirizzoStr.isEmpty()) {
            try {
                indirizzo = gestioneUtenti.elencaIndirizzi(utente.getId()).stream()
                        .filter(i -> i.getId() == Integer.parseInt(idIndirizzoStr)).findFirst().orElse(null);
            } catch (Exception e) {
                indirizzo = null;
            }
        }

        MetodoPagamento metodo = null;
        try { metodo = MetodoPagamento.valueOf(metodoStr); } catch (Exception ignored) {}

        DatiPagamento dp = new DatiPagamento(numeroCarta, intestatario, scadenza, cvv);
        DatiCheckout dati = new DatiCheckout(indirizzo, metodo, dp);

        try {
            it.unisa.wondervault.bean.Ordine ordine = getGestioneOrdini().finalizzaOrdine((Cliente) utente, carrello, dati);
            session.removeAttribute("carrello");
            request.setAttribute("ordine", ordine);
            request.getRequestDispatcher("/WEB-INF/view/confermaOrdine.jsp").forward(request, response);
        } catch (CarrelloVuotoException e) {
            session.setAttribute("erroreCarrello", "Il carrello è vuoto.");
            response.sendRedirect(request.getContextPath() + "/carrello");
        } catch (DatiNonValidiException e) {
            request.setAttribute("erroreCheckout", e.getMessage());
            doGet(request, response);
        } catch (RisorsaNonTrovataException e) {
            request.setAttribute("erroreCheckout", e.getMessage());
            doGet(request, response);
        } catch (CodiceScontoNonValidoException e) {
            session.setAttribute("erroreCarrello", "Codice sconto non più valido.");
            response.sendRedirect(request.getContextPath() + "/carrello");
        } catch (ProdottoNonDisponibileException e) {
            session.setAttribute("erroreCarrello", e.getMessage());
            response.sendRedirect(request.getContextPath() + "/carrello");
        } catch (StockInsufficientException e) {
            session.setAttribute("erroreCarrello", "Disponibilità insufficiente per un prodotto. Controlla il carrello.");
            response.sendRedirect(request.getContextPath() + "/carrello");
        } catch (PagamentoRifiutatoException e) {
            session.setAttribute("erroreCarrello", "Pagamento rifiutato. Riprova con un'altra carta.");
            response.sendRedirect(request.getContextPath() + "/carrello");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("erroreCheckout", "Si è verificato un problema durante l'elaborazione dell'ordine.");
            doGet(request, response);
        }
    }
}
