package control;

<<<<<<< HEAD
import it.unisa.wondervault.bean.Ordine;
import it.unisa.wondervault.bean.Utente;
import it.unisa.wondervault.bean.Ruolo;
import it.unisa.wondervault.ordini.GestioneOrdini;
import it.unisa.wondervault.ordini.GestioneOrdiniImpl;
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
import java.util.List;

@WebServlet("/admin/ordini")
public class AdminOrdiniServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final GestioneOrdini gestioneOrdini;

    public AdminOrdiniServlet() {
        GestioneCatalogo catalogo = new GestioneCatalogoImpl();
        GestioneInventario inventario = new GestioneInventarioImpl();
        it.unisa.wondervault.ordini.GestioneCarrello carrelloSvc =
            new it.unisa.wondervault.ordini.GestioneCarrelloImpl(catalogo, inventario);
        this.gestioneOrdini = new GestioneOrdiniImpl(
            (it.unisa.wondervault.ordini.GestioneCarrelloImpl) carrelloSvc,
            inventario,
            new it.unisa.wondervault.esterni.PagamentoSimulato(),
            new it.unisa.wondervault.esterni.EmailServiceSimulato());
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Utente utente = (session != null) ? (Utente) session.getAttribute("utenteLoggato") : null;
        if (utente == null || (utente.getRuolo() != Ruolo.AMMINISTRATORE && utente.getRuolo() != Ruolo.GESTORE_MAGAZZINO)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        String azione = request.getParameter("azione");
        if ("spedisci".equals(azione)) {
            try {
                int numero = Integer.parseInt(request.getParameter("numero"));
                String tracking = request.getParameter("tracking");
                gestioneOrdini.spedisciOrdine(numero, tracking);
                session.setAttribute("messaggioCarrello", "Ordine #" + numero + " spedito.");
            } catch (Exception e) {
                session.setAttribute("erroreCarrello", e.getMessage());
            }
            response.sendRedirect(request.getContextPath() + "/admin/ordini");
            return;
        }

        try {
            List<Ordine> daEvadere = gestioneOrdini.elencaOrdiniDaEvadere();
            request.setAttribute("ordiniDaEvadere", daEvadere);
        } catch (Exception e) {
            request.setAttribute("ordiniDaEvadere", java.util.Collections.emptyList());
        }
        request.setAttribute("paginaAttiva", "adminOrdini");
        request.getRequestDispatcher("/WEB-INF/view/admin/monitoraggioOrdini.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
=======
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.OrdineDAO;
import model.Ordine;

@WebServlet("/admin/ordini")
public class AdminOrdiniServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    	HttpSession session = request.getSession(false);
	
	    	if (session == null || session.getAttribute("sessionToken") == null || !"admin".equals(session.getAttribute("ruolo"))) {
	    	    response.sendError(HttpServletResponse.SC_FORBIDDEN);
	    	    return;
	    	}

        String dataInizio = request.getParameter("dataInizio");
        String dataFine = request.getParameter("dataFine");
        String idCliente = request.getParameter("idCliente");

        OrdineDAO dao = new OrdineDAO();
        List<Ordine> tuttiGliOrdini = dao.getOrdiniPerAdminFiltri(dataInizio, dataFine, idCliente);

        request.setAttribute("ordini", tuttiGliOrdini);
        request.getRequestDispatcher("/WEB-INF/view/admin/monitoraggioOrdini.jsp").forward(request, response);
    }
}
>>>>>>> refs/remotes/origin/main
