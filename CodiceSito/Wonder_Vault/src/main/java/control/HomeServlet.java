package control;

import it.unisa.wondervault.bean.FiltroCatalogo;
import it.unisa.wondervault.bean.Prodotto;
import it.unisa.wondervault.catalogo.GestioneCatalogo;
import it.unisa.wondervault.catalogo.GestioneCatalogoImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final GestioneCatalogo catalogo = new GestioneCatalogoImpl();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Prodotto> prodotti;
        try {
            // Home: mostra i primi prodotti attivi (nessun filtro), pagina 1
            prodotti = catalogo.filtra(new FiltroCatalogo(), 1);
            if (prodotti != null && prodotti.size() > 4) {
                prodotti = prodotti.subList(0, 4);
            }
        } catch (Exception e) {
            prodotti = java.util.Collections.emptyList();
        }
        request.setAttribute("prodottiPiuVenduti", prodotti);
        request.getRequestDispatcher("/WEB-INF/view/index.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
