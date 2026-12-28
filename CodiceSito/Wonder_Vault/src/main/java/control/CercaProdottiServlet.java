package control;

import it.unisa.wondervault.bean.Prodotto;
import it.unisa.wondervault.catalogo.GestioneCatalogo;
import it.unisa.wondervault.catalogo.GestioneCatalogoImpl;
import it.unisa.wondervault.eccezioni.WonderVaultException.DatiNonValidiException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/CercaProdottiServlet")
public class CercaProdottiServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final GestioneCatalogo catalogo = new GestioneCatalogoImpl();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String query = request.getParameter("query");
        String paginaStr = request.getParameter("pagina");
        int pagina = 1;
        try { pagina = Integer.parseInt(paginaStr); if (pagina < 1) pagina = 1; } catch (Exception ignored) {}

        List<Prodotto> risultati;
        String errore = null;
        try {
            risultati = catalogo.cercaPerParolaChiave(query, pagina);
        } catch (DatiNonValidiException e) {
            risultati = java.util.Collections.emptyList();
            errore = e.getMessage();
        } catch (Exception e) {
            risultati = java.util.Collections.emptyList();
            errore = "Errore nella ricerca";
        }

        request.setAttribute("risultatiRicerca", risultati);
        request.setAttribute("queryRicerca", query);
        request.setAttribute("erroreRicerca", errore);
        request.setAttribute("paginaAttiva", "ricerca");
        request.getRequestDispatcher("/WEB-INF/view/risultatiRicerca.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
