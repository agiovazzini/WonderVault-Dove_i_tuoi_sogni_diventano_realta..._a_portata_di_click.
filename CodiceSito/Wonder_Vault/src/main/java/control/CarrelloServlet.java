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
import model.Carrello;

@WebServlet("/carrello") // Mappa l'URL pulito chiamato dall'header
public class CarrelloServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Riallinea il carrello al magazzino corrente prima di mostrarlo
        HttpSession session = request.getSession();
        Carrello carrello = (Carrello) session.getAttribute("carrello");
        if (carrello != null && !carrello.getItems().isEmpty()) {
            List<String> avvisi = new CarrelloDAO().sincronizzaCarrello(carrello);
            if (!avvisi.isEmpty()) {
                String nuovoAvviso = String.join(" ", avvisi);
                Object precedente = session.getAttribute("erroreCarrello");
                if (precedente != null && !precedente.toString().trim().isEmpty()) {
                    nuovoAvviso = precedente.toString() + " " + nuovoAvviso;
                }
                session.setAttribute("erroreCarrello", nuovoAvviso);
            }
        }

        // Inoltra la richiesta alla vista del carrello protetta sotto WEB-INF
        request.getRequestDispatcher("/WEB-INF/view/carrello.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
