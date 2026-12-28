package control;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.ProdottoDAO;
import model.Prodotto;

@WebServlet("/catalogo") // URL pulito visualizzato nel browser
public class CatalogoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ProdottoDAO dao = new ProdottoDAO();

        // 1. Leggiamo i parametri di filtro dall'URL (es: /catalogo?categoria=accessori&franchise=Marvel&prezzo=asc)
        String categoria = request.getParameter("categoria");
        String franchise = request.getParameter("franchise");
        String prezzo = request.getParameter("prezzo");

        // 2. Normalizziamo la categoria: nulla/vuota significa "tutti"
        if (categoria == null || categoria.trim().isEmpty()) {
            categoria = "tutti";
        } else {
            categoria = categoria.trim().toLowerCase();
        }

        // 3. Franchise: accettiamo solo valori realmente presenti a catalogo
        List<String> franchigie = dao.getAllFranchises();
        String franchiseAttiva = null;
        if (franchise != null && !franchise.trim().isEmpty()) {
            for (String f : franchigie) {
                if (f.equalsIgnoreCase(franchise.trim())) {
                    franchiseAttiva = f;
                    break;
                }
            }
        }

        // 4. Ordinamento per prezzo: solo "asc" o "desc" (altrimenti ordine predefinito)
        String prezzoAttivo = null;
        if ("asc".equalsIgnoreCase(prezzo) || "desc".equalsIgnoreCase(prezzo)) {
            prezzoAttivo = prezzo.toLowerCase();
        }

        // 5. Recupero prodotti con i filtri selezionati
        List<Prodotto> listaProdotti = dao.getProdottiFiltrati(categoria, franchiseAttiva, prezzoAttivo);

        // 6. Passiamo i dati alla JSP
        request.setAttribute("prodotti", listaProdotti);
        request.setAttribute("categoriaAttiva", categoria);
        request.setAttribute("franchiseAttiva", franchiseAttiva);
        request.setAttribute("prezzoAttivo", prezzoAttivo);
        request.setAttribute("franchigie", franchigie);
        request.setAttribute("paginaAttiva", "catalogo");

        // 7. Inoltriamo internamente alla vista protetta in WEB-INF
        request.getRequestDispatcher("/WEB-INF/view/catalogo.jsp").forward(request, response);
    }
}
