package control;

import it.unisa.wondervault.bean.Ruolo;
import it.unisa.wondervault.bean.Utente;
import it.unisa.wondervault.utenti.GestioneUtenti;
import it.unisa.wondervault.utenti.GestioneUtentiImpl;
import it.unisa.wondervault.eccezioni.WonderVaultException.AccessoNegatoException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final GestioneUtenti gestioneUtenti = new GestioneUtentiImpl();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/view/login.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || email.trim().isEmpty() || password == null || password.isEmpty()) {
            request.setAttribute("erroreLogin", "username o password non valide");
            request.getRequestDispatcher("/WEB-INF/view/login.jsp").forward(request, response);
            return;
        }

        try {
            Utente utente = gestioneUtenti.autentica(email, password);

            HttpSession oldSession = request.getSession(false);
            if (oldSession != null) {
                oldSession.invalidate();
            }

            HttpSession session = request.getSession(true);
            session.setAttribute("utenteLoggato", utente);
            session.setAttribute("ruolo", utente.getRuolo());
            session.setAttribute("ruoloString", utente.getRuolo().name().toLowerCase());
            session.setAttribute("sessionToken", java.util.UUID.randomUUID().toString());
            session.setAttribute("carrello", new it.unisa.wondervault.bean.Carrello());

            response.sendRedirect(request.getContextPath() + "/catalogo");
        } catch (AccessoNegatoException e) {
            request.setAttribute("erroreLogin", "username o password non valide");
            request.getRequestDispatcher("/WEB-INF/view/login.jsp").forward(request, response);
        }
    }
}
