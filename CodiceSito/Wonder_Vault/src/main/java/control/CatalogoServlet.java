package control;

import it.unisa.wondervault.bean.Categoria;
import it.unisa.wondervault.bean.FiltroCatalogo;
import it.unisa.wondervault.bean.Franchise;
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

@WebServlet("/catalogo")
public class CatalogoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final GestioneCatalogo catalogo = new GestioneCatalogoImpl();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String categoriaNome = request.getParameter("categoria");
        String franchiseNome = request.getParameter("franchise");
        String prezzo = request.getParameter("prezzo");
        String paginaStr = request.getParameter("pagina");

        FiltroCatalogo filtro = new FiltroCatalogo();
        // Risoluzione nome -> id (retrocompatibile con parametri string)
        try {
            List<Categoria> categorie = catalogo.elencaCategorie();
            if (categoriaNome != null && !categoriaNome.trim().isEmpty() && !"tutti".equalsIgnoreCase(categoriaNome)) {
                for (Categoria c : categorie) {
                    if (c.getNome().equalsIgnoreCase(categoriaNome.trim())) {
                        filtro.setIdCategoria(c.getId());
                        break;
                    }
                }
            }
            List<Franchise> franchise = catalogo.elencaFranchise();
            if (franchiseNome != null && !franchiseNome.trim().isEmpty()) {
                for (Franchise f : franchise) {
                    if (f.getNome().equalsIgnoreCase(franchiseNome.trim())) {
                        filtro.setIdFranchise(f.getId());
                        break;
                    }
                }
            }
            // prezzo: "asc"/"desc" -> ordinamento gestito in JSP/DAO; qui ignorato (filtro per fascia se fornito come min-max)
        } catch (Exception e) {
            // ignora errori di risoluzione, filtro vuoto
        }

        int pagina = 1;
        try { pagina = Integer.parseInt(paginaStr); if (pagina < 1) pagina = 1; } catch (Exception ignored) {}

        List<Prodotto> prodotti;
        try {
            prodotti = catalogo.filtra(filtro, pagina);
        } catch (Exception e) {
            prodotti = java.util.Collections.emptyList();
        }

        List<Categoria> categorie;
        List<Franchise> franchigie;
        try { categorie = catalogo.elencaCategorie(); } catch (Exception e) { categorie = java.util.Collections.emptyList(); }
        try { franchigie = catalogo.elencaFranchise(); } catch (Exception e) { franchigie = java.util.Collections.emptyList(); }

        request.setAttribute("prodotti", prodotti);
        request.setAttribute("categoriaAttiva", categoriaNome == null ? "tutti" : categoriaNome.toLowerCase());
        request.setAttribute("franchiseAttiva", franchiseNome);
        request.setAttribute("prezzoAttivo", prezzo);
        request.setAttribute("categorie", categorie);
        request.setAttribute("franchigie", franchigie);
        request.setAttribute("paginaAttiva", "catalogo");
        request.setAttribute("paginaCorrente", pagina);

        request.getRequestDispatcher("/WEB-INF/view/catalogo.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
