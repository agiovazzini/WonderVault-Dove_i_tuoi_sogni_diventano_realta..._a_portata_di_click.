package control;

import it.unisa.wondervault.persistenza.UtenteDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/verificaEmail")
public class VerificaEmailServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final UtenteDAO dao = new UtenteDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String email = request.getParameter("email");

        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");

        if (email == null || email.trim().isEmpty()) {
            response.getWriter().write("vuota");
            return;
        }

        boolean esiste = dao.trovaPerEmail(email.trim()) != null;

        if (esiste) {
            response.getWriter().write("occupata");
        } else {
            response.getWriter().write("libera");
        }
    }
}
