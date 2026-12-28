package control;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.CarrelloDAO;
import dao.OrdineDAO;
import dao.ProdottoDAO;
import model.Carrello;
import model.Prodotto;
import model.Utente;
import model.ItemCarrello; 

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    	HttpSession session = request.getSession(false);
	    	Utente utenteLoggato = (session != null) ? (Utente) session.getAttribute("utenteLoggato") : null;
	    	Carrello carrello = (session != null) ? (Carrello) session.getAttribute("carrello") : null;
	
	    	if (session == null || session.getAttribute("sessionToken") == null || utenteLoggato == null) {
	    	    request.setAttribute("erroreLogin", "Devi effettuare l'accesso o registrarti per completare l'acquisto!");
	    	    request.getRequestDispatcher("/WEB-INF/view/login.jsp").forward(request, response);
	    	    return;
	    	}

        // Riallinea il carrello al magazzino corrente: se cambia qualcosa
        // l'utente torna al carrello per rivedere quantità e totale.
        if (carrello != null && !carrello.getItems().isEmpty()) {
            List<String> avvisi = new CarrelloDAO().sincronizzaCarrello(carrello);
            if (!avvisi.isEmpty()) {
                session.setAttribute("erroreCarrello", String.join(" ", avvisi));
                response.sendRedirect(request.getContextPath() + "/carrello");
                return;
            }
        }

        if (carrello == null || carrello.getItems().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/carrello");
            return;
        }

        request.getRequestDispatcher("/WEB-INF/view/checkout.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    	HttpSession session = request.getSession(false);
	    	Utente utenteLoggato = (session != null) ? (Utente) session.getAttribute("utenteLoggato") : null;
	    	Carrello carrello = (session != null) ? (Carrello) session.getAttribute("carrello") : null;
	
	    	if (session == null || session.getAttribute("sessionToken") == null || utenteLoggato == null || carrello == null || carrello.getItems().isEmpty()) {
	    	    response.sendRedirect(request.getContextPath() + "/home");
	    	    return;
	    	}

        // Validazione finale contro il magazzino aggiornato
        ProdottoDAO prodottoDAO = new ProdottoDAO();
        for (ItemCarrello item : carrello.getItems()) {
            Prodotto fresco = prodottoDAO.getProdottoById(item.getProdotto().getId());
            if (fresco == null || fresco.getQuantitaMagazzino() <= 0) {
                String nome = (fresco != null) ? fresco.getNome() : item.getProdotto().getNome();
                session.setAttribute("erroreCarrello",
                        "Il prodotto \"" + nome + "\" non è più disponibile. Controlla il carrello prima di ordinare.");
                response.sendRedirect(request.getContextPath() + "/carrello");
                return;
            }
            if (item.getQuantita() > fresco.getQuantitaMagazzino()) {
                session.setAttribute("erroreCarrello",
                        "La quantità richiesta per \"" + fresco.getNome() + "\" supera la disponibilità ("
                                + fresco.getQuantitaMagazzino() + "). Controlla il carrello prima di ordinare.");
                response.sendRedirect(request.getContextPath() + "/carrello");
                return;
            }
            // Manteniamo prezzo e dati aggiornati per il totale e il dettaglio ordine
            item.setProdotto(fresco);
        }

        String indirizzo = request.getParameter("indirizzo");
        String citta = request.getParameter("citta");
        String cap = request.getParameter("cap");
        String metodoPagamento = request.getParameter("metodoPagamento");

        double totaleEuro = 0;
       
        for (ItemCarrello item : carrello.getItems()) {
            totaleEuro += (item.getProdotto().getPrezzo() * item.getQuantita());
        }

        OrdineDAO ordineDao = new OrdineDAO();
        try {
            boolean esito = ordineDao.salvaOrdine(utenteLoggato.getId(), totaleEuro, indirizzo, citta, cap, metodoPagamento, carrello);

            if (esito) {
                session.removeAttribute("carrello");
                request.setAttribute("messaggioSuccesso", "Grazie del tuo acquisto! Il tuo ordine è stato ricevuto con successo.");
                request.getRequestDispatcher("/WEB-INF/view/confermaOrdine.jsp").forward(request, response);
            } else {
                request.setAttribute("erroreCheckout", "Si è verificato un problema durante l'elaborazione dell'ordine. Riprova.");
                request.getRequestDispatcher("/WEB-INF/view/checkout.jsp").forward(request, response);
            }
        } catch (OrdineDAO.StockInsufficienteException e) {
            session.setAttribute("erroreCarrello", e.getMessage() + " Controlla le quantità nel carrello.");
            response.sendRedirect(request.getContextPath() + "/carrello");
        }
    }
}
