package control;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.ProdottoDAO;
import model.Carrello;
import model.ItemCarrello;
import model.Prodotto;

@WebServlet("/AggiungiAlCarrello")
public class AggiungiAlCarrelloServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();

        Carrello carrello = (Carrello) session.getAttribute("carrello");
        if (carrello == null) {
            carrello = new Carrello();
            session.setAttribute("carrello", carrello);
        }

        Prodotto p = null;
        try {
            int idProdotto = Integer.parseInt(request.getParameter("id"));
            p = new ProdottoDAO().getProdottoById(idProdotto);
        } catch (NumberFormatException e) {
            System.err.println("ID prodotto non valido nella richiesta di aggiunta al carrello.");
        }

        if (p != null) {
            int disponibili = p.getQuantitaMagazzino();
            int giaNelCarrello = carrello.getQuantitaProdotto(p.getId());

            if (disponibili <= 0) {
                session.setAttribute("erroreCarrello",
                        "Il prodotto \"" + p.getNome() + "\" è esaurito e non può essere aggiunto al carrello.");
            } else if (giaNelCarrello >= disponibili) {
                // Aggiorno comunque i dati del prodotto già presente in carrello
                ItemCarrello esistente = carrello.getItem(p.getId());
                if (esistente != null) {
                    esistente.setProdotto(p);
                }
                session.setAttribute("erroreCarrello",
                        "Hai raggiunto la quantità massima disponibile per \"" + p.getNome() + "\" (" + disponibili + ").");
            } else {
                carrello.aggiungiProdotto(p, 1);
                session.removeAttribute("erroreCarrello");
                session.setAttribute("messaggioCarrello", "\"" + p.getNome() + "\" è stato aggiunto al carrello.");
                System.out.println("Aggiunto al carrello: " + p.getNome() + ". Totale elementi: " + carrello.getItems().size());
            }
        }

        // Gestione intelligente del ritorno alla pagina precedente
        String paginaProvenienza = request.getHeader("referer");

        if (paginaProvenienza != null && !paginaProvenienza.isEmpty()) {
            response.sendRedirect(paginaProvenienza);
        } else {
            // CORRETTO: Rimanda alla Servlet della home, non al file JSP protetto!
            response.sendRedirect(request.getContextPath() + "/home");
        }
    }

    // Intercetta i form inviati in POST dal catalogo
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}