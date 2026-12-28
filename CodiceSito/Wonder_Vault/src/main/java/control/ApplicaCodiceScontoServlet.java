package control;

import it.unisa.wondervault.bean.Cliente;
import it.unisa.wondervault.bean.Utente;
import it.unisa.wondervault.bean.Ruolo;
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

@WebServlet("/ApplicaCodiceSconto")
public class ApplicaCodiceScontoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final GestioneCarrello carrelloSvc;

    public ApplicaCodiceScontoServlet() {
        GestioneCatalogo catalogo = new GestioneCatalogoImpl();
        GestioneInventario inventario = new GestioneInventarioImpl();
        this.carrelloSvc = new GestioneCarrelloImpl(catalogo, inventario);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Utente utente = (session != null) ? (Utente) session.getAttribute("utenteLoggato") : null;
        Carrello carrello = (session != null) ? (Carrello) session.getAttribute("carrello") : null;
        if (utente == null || utente.getRuolo() != Ruolo.CLIENTE || carrello == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        String codice = request.getParameter("codice");
        try {
            carrelloSvc.applicaCodiceSconto(carrello, (Cliente) utente, codice);
            session.setAttribute("messaggioCarrello", "Codice sconto applicato.");
        } catch (CarrelloVuotoException e) {
            session.setAttribute("erroreCarrello", "Il carrello è vuoto.");
        } catch (CodiceScontoNonValidoException e) {
            session.setAttribute("erroreCarrello", "Codice sconto non valido.");
        } catch (Exception e) {
            session.setAttribute("erroreCarrello", "Errore nell'applicazione del codice sconto.");
        }
        response.sendRedirect(request.getContextPath() + "/carrello");
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
