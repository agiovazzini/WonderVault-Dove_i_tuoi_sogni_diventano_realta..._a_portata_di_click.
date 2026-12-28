package control;

<<<<<<< HEAD
import it.unisa.wondervault.bean.Cliente;
import it.unisa.wondervault.bean.Indirizzo;
import it.unisa.wondervault.bean.Ordine;
import it.unisa.wondervault.bean.Utente;
import it.unisa.wondervault.bean.Ruolo;
import it.unisa.wondervault.utenti.GestioneUtenti;
import it.unisa.wondervault.utenti.GestioneUtentiImpl;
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

@WebServlet("/area-personale")
public class AreaPersonaleServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final GestioneUtenti gestioneUtenti = new GestioneUtentiImpl();
    private final GestioneOrdini gestioneOrdini;

    public AreaPersonaleServlet() {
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
        if (utente == null || utente.getRuolo() != Ruolo.CLIENTE) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        try {
            List<Indirizzo> indirizzi = gestioneUtenti.elencaIndirizzi(utente.getId());
            request.setAttribute("indirizzi", indirizzi);
        } catch (Exception e) {
            request.setAttribute("indirizzi", java.util.Collections.emptyList());
        }

        try {
            List<Ordine> ordini = gestioneOrdini.elencaOrdini((Cliente) utente);
            request.setAttribute("ordini", ordini);
        } catch (Exception e) {
            request.setAttribute("ordini", java.util.Collections.emptyList());
        }

        request.getRequestDispatcher("/WEB-INF/view/areaPersonale.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Utente utente = (session != null) ? (Utente) session.getAttribute("utenteLoggato") : null;
        if (utente == null || utente.getRuolo() != Ruolo.CLIENTE) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String azione = request.getParameter("azione");
        try {
            if ("aggiungi".equals(azione)) {
                Indirizzo i = new Indirizzo();
                i.setDestinatario(request.getParameter("destinatario"));
                i.setVia(request.getParameter("via"));
                i.setCivico(request.getParameter("civico"));
                i.setCap(request.getParameter("cap"));
                i.setCitta(request.getParameter("citta"));
                i.setProvincia(request.getParameter("provincia"));
                i.setNazione(request.getParameter("nazione"));
                gestioneUtenti.aggiungiIndirizzo(utente.getId(), i);
                session.setAttribute("messaggioCarrello", "Indirizzo aggiunto.");
            } else if ("modifica".equals(azione)) {
                int idIndirizzo = Integer.parseInt(request.getParameter("idIndirizzo"));
                Indirizzo i = new Indirizzo();
                i.setId(idIndirizzo);
                i.setDestinatario(request.getParameter("destinatario"));
                i.setVia(request.getParameter("via"));
                i.setCivico(request.getParameter("civico"));
                i.setCap(request.getParameter("cap"));
                i.setCitta(request.getParameter("citta"));
                i.setProvincia(request.getParameter("provincia"));
                i.setNazione(request.getParameter("nazione"));
                gestioneUtenti.modificaIndirizzo(utente.getId(), idIndirizzo, i);
                session.setAttribute("messaggioCarrello", "Indirizzo aggiornato.");
            }
        } catch (DatiNonValidiException e) {
            session.setAttribute("erroreCarrello", "Dati indirizzo non validi: " + e.getMessage());
        } catch (RisorsaNonTrovataException e) {
            session.setAttribute("erroreCarrello", e.getMessage());
        } catch (Exception e) {
            session.setAttribute("erroreCarrello", "Errore nella gestione dell'indirizzo.");
        }
        response.sendRedirect(request.getContextPath() + "/area-personale");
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
import dao.RichiestaPreventivoDAO; 
import model.Ordine;
import model.RichiestaSuMisura;   
import model.Utente;

@WebServlet("/area-personale") 
public class AreaPersonaleServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
            HttpSession session = request.getSession(false); 
            Utente utenteLoggato = (session != null) ? (Utente) session.getAttribute("utenteLoggato") : null;
    
            // Protezione di sicurezza: se l'utente non è loggato non può vedere il profilo
            if (session == null || session.getAttribute("sessionToken") == null || utenteLoggato == null) {
                request.setAttribute("erroreLogin", "Devi prima effettuare il login per accedere alla tua area riservata!");
                request.getRequestDispatcher("/WEB-INF/view/login.jsp").forward(request, response);
                return;
            }

        // 1. Se è loggato, prendiamo lo storico dei suoi ordini tradizionali
        OrdineDAO ordineDao = new OrdineDAO();
        List<Ordine> storicoOrdini = ordineDao.getOrdiniPerUtente(utenteLoggato.getId());
        request.setAttribute("storicoOrdini", storicoOrdini);

        // 2. Prendiamo lo storico delle sue richieste su misura
        RichiestaPreventivoDAO preventivoDao = new RichiestaPreventivoDAO();
        List<RichiestaSuMisura> mieRichieste = preventivoDao.getRichiesteByUtente(utenteLoggato.getId());
        request.setAttribute("mieRichieste", mieRichieste); 

        request.getRequestDispatcher("/WEB-INF/view/areaPersonale.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
>>>>>>> refs/remotes/origin/main
