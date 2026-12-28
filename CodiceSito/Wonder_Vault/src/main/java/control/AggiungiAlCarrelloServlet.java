package control;

<<<<<<< HEAD
import it.unisa.wondervault.bean.Carrello;
import it.unisa.wondervault.ordini.GestioneCarrello;
import it.unisa.wondervault.ordini.GestioneCarrelloImpl;
import it.unisa.wondervault.catalogo.GestioneCatalogo;
import it.unisa.wondervault.catalogo.GestioneCatalogoImpl;
import it.unisa.wondervault.inventario.GestioneInventario;
import it.unisa.wondervault.inventario.GestioneInventarioImpl;
import it.unisa.wondervault.eccezioni.WonderVaultException.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/AggiungiAlCarrello")
public class AggiungiAlCarrelloServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final GestioneCarrello carrelloSvc;

    public AggiungiAlCarrelloServlet() {
        GestioneCatalogo catalogo = new GestioneCatalogoImpl();
        GestioneInventario inventario = new GestioneInventarioImpl();
        this.carrelloSvc = new GestioneCarrelloImpl(catalogo, inventario);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Carrello carrello = (Carrello) session.getAttribute("carrello");
        if (carrello == null) {
            carrello = new Carrello();
            session.setAttribute("carrello", carrello);
        }

        String idParam = request.getParameter("id");
        String qtaParam = request.getParameter("quantita");
        int quantita = 1;
        try { quantita = Integer.parseInt(qtaParam); if (quantita < 1) quantita = 1; } catch (Exception ignored) {}

        try {
            int idProdotto = Integer.parseInt(idParam);
            int righe = carrelloSvc.aggiungiProdotto(carrello, idProdotto, quantita);
            session.removeAttribute("erroreCarrello");
            session.setAttribute("messaggioCarrello", "Prodotto aggiunto al carrello (righe: " + righe + ").");
        } catch (NumberFormatException e) {
            session.setAttribute("erroreCarrello", "ID prodotto non valido.");
        } catch (ProdottoNonDisponibileException e) {
            session.setAttribute("erroreCarrello", "Il prodotto non è più disponibile.");
        } catch (StockInsufficientException e) {
            session.setAttribute("erroreCarrello", "Disponibilità insufficiente (massima: "
                    + (e.getQuantitaMassima() != null ? e.getQuantitaMassima() : "0") + ").");
        } catch (Exception e) {
            session.setAttribute("erroreCarrello", "Errore nell'aggiunta al carrello.");
        }

        String referer = request.getHeader("referer");
        if (referer != null && !referer.isEmpty()) {
            response.sendRedirect(referer);
        } else {
            response.sendRedirect(request.getContextPath() + "/home");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
=======
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.ProdottoDAO;
import model.Carrello;
import model.Prodotto;

@WebServlet("/AggiungiAlCarrello")
public class AggiungiAlCarrelloServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int idProdotto = Integer.parseInt(request.getParameter("id"));
        HttpSession session = request.getSession();
        
        Carrello carrello = (Carrello) session.getAttribute("carrello");
        if (carrello == null) {
            carrello = new Carrello();
            session.setAttribute("carrello", carrello);
        }
        
        ProdottoDAO dao = new ProdottoDAO();
        Prodotto p = dao.getProdottoById(idProdotto); 
        
        if (p != null) {
            carrello.aggiungiProdotto(p, 1);
            System.out.println("Aggiunto al carrello: " + p.getNome() + ". Totale elementi: " + carrello.getItems().size());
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
>>>>>>> refs/remotes/origin/main
