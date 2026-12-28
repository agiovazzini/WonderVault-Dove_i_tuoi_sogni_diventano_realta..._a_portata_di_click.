package control;

<<<<<<< HEAD
import it.unisa.wondervault.bean.Utente;
import it.unisa.wondervault.utenti.GestioneUtenti;
import it.unisa.wondervault.utenti.GestioneUtentiImpl;
import it.unisa.wondervault.eccezioni.WonderVaultException.DatiNonValidiException;
import it.unisa.wondervault.eccezioni.WonderVaultException.EmailGiaRegistrataException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/registrazione")
public class RegistrazioneServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final GestioneUtenti gestioneUtenti = new GestioneUtentiImpl();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/view/registrazione.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String nome = request.getParameter("nome");
        String cognome = request.getParameter("cognome");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            Utente nuovoUtente = gestioneUtenti.registraCliente(nome, cognome, email, password);
            // Registrazione riuscita: avvia sessione con il nuovo cliente e redirect al "mio Vault"
            HttpSession session = request.getSession(true);
            session.setAttribute("utenteLoggato", nuovoUtente);
            session.setAttribute("ruolo", nuovoUtente.getRuolo());
            session.setAttribute("ruoloString", nuovoUtente.getRuolo().name().toLowerCase());
            session.setAttribute("sessionToken", java.util.UUID.randomUUID().toString());
            session.setAttribute("carrello", new it.unisa.wondervault.bean.Carrello());
            response.sendRedirect(request.getContextPath() + "/area-personale");
        } catch (DatiNonValidiException e) {
            request.setAttribute("erroreRegistrazione", e.getMessage());
            request.setAttribute("campiNonValidi", e.getCampi());
            request.getRequestDispatcher("/WEB-INF/view/registrazione.jsp").forward(request, response);
        } catch (EmailGiaRegistrataException e) {
            request.setAttribute("erroreRegistrazione", "L'e-mail è già in uso");
            request.getRequestDispatcher("/WEB-INF/view/registrazione.jsp").forward(request, response);
        }
    }
}
=======
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.UtenteDAO;
import model.Utente;

@WebServlet("/registrazione") // URL pulito mappato
public class RegistrazioneServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Richiesta in GET: mostra semplicemente la pagina di registrazione
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/view/registrazione.jsp").forward(request, response);
    }

    // Richiesta in POST: elabora l'inserimento dei dati inviati dal form
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String nome = request.getParameter("nome");
        String cognome = request.getParameter("cognome");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Impacchettiamo i dati dentro il Bean Utente
        Utente nuovoUtente = new Utente();
        nuovoUtente.setNome(nome);
        nuovoUtente.setCognome(cognome);
        nuovoUtente.setEmail(email);
        nuovoUtente.setPassword(password);

        UtenteDAO dao = new UtenteDAO();
        boolean registrato = dao.registraUtente(nuovoUtente);

        if (registrato) {
            // REGISTRAZIONE RIUSCITA: Reindirizziamo l'utente alla Servlet di Login
            response.sendRedirect(request.getContextPath() + "/login");
        } else {
            // REGISTRAZIONE FALLITA (es. errore SQL o vincolo di email unica violato)
            request.setAttribute("erroreRegistrazione", "Impossibile completare la registrazione. L'email potrebbe essere già in uso.");
            request.getRequestDispatcher("/WEB-INF/view/registrazione.jsp").forward(request, response);
        }
    }
}
>>>>>>> refs/remotes/origin/main
