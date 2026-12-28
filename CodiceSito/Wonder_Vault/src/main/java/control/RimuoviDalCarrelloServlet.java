package control;

<<<<<<< HEAD
import it.unisa.wondervault.bean.Carrello;
import it.unisa.wondervault.ordini.GestioneCarrello;
import it.unisa.wondervault.ordini.GestioneCarrelloImpl;
import it.unisa.wondervault.catalogo.GestioneCatalogo;
import it.unisa.wondervault.catalogo.GestioneCatalogoImpl;
import it.unisa.wondervault.inventario.GestioneInventario;
import it.unisa.wondervault.inventario.GestioneInventarioImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/RimuoviDalCarrello")
public class RimuoviDalCarrelloServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final GestioneCarrello carrelloSvc;

    public RimuoviDalCarrelloServlet() {
        GestioneCatalogo catalogo = new GestioneCatalogoImpl();
        GestioneInventario inventario = new GestioneInventarioImpl();
        this.carrelloSvc = new GestioneCarrelloImpl(catalogo, inventario);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Carrello carrello = (Carrello) session.getAttribute("carrello");
        if (carrello == null) {
            response.sendRedirect(request.getContextPath() + "/carrello");
            return;
        }
        try {
            int idProdotto = Integer.parseInt(request.getParameter("id"));
            carrelloSvc.rimuoviProdotto(carrello, idProdotto);
            session.setAttribute("messaggioCarrello", "Prodotto rimosso dal carrello.");
        } catch (Exception e) {
            session.setAttribute("erroreCarrello", "Errore nella rimozione.");
        }
        response.sendRedirect(request.getContextPath() + "/carrello");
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

import model.Carrello;

@WebServlet("/RimuoviDalCarrello")
public class RimuoviDalCarrelloServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int idProdotto = Integer.parseInt(idParam);
                HttpSession session = request.getSession();
                Carrello carrello = (Carrello) session.getAttribute("carrello");
                
                if (carrello != null) {
                    carrello.rimuoviProdotto(idProdotto);
                    System.out.println("Prodotto ID " + idProdotto + " rimosso.");
                }
            } catch (NumberFormatException e) {
                System.err.println("Errore nel parsing dell'ID.");
            }
        }
        
        // CORRETTO: Rimanda alla CarrelloServlet mappata su /carrello
        response.sendRedirect(request.getContextPath() + "/carrello");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
>>>>>>> refs/remotes/origin/main
