package control;

<<<<<<< HEAD
import it.unisa.wondervault.bean.Carrello;
import it.unisa.wondervault.ordini.GestioneCarrello;
import it.unisa.wondervault.ordini.GestioneCarrelloImpl;
import it.unisa.wondervault.catalogo.GestioneCatalogo;
import it.unisa.wondervault.catalogo.GestioneCatalogoImpl;
import it.unisa.wondervault.inventario.GestioneInventario;
import it.unisa.wondervault.inventario.GestioneInventarioImpl;
import it.unisa.wondervault.eccezioni.WonderVaultException.RisorsaNonTrovataException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/AggiornaQuantita")
public class AggiornaQuantitaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final GestioneCarrello carrelloSvc;

    public AggiornaQuantitaServlet() {
        GestioneCatalogo catalogo = new GestioneCatalogoImpl();
        GestioneInventario inventario = new GestioneInventarioImpl();
        this.carrelloSvc = new GestioneCarrelloImpl(catalogo, inventario);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        elabora(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        elabora(request, response);
    }

    private void elabora(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession();
        Carrello carrello = (Carrello) session.getAttribute("carrello");
        if (carrello == null) {
            response.sendRedirect(request.getContextPath() + "/carrello");
            return;
        }

        try {
            int idProdotto = Integer.parseInt(request.getParameter("id"));
            int nuovaQuantita = Integer.parseInt(request.getParameter("quantita"));

            if (nuovaQuantita <= 0) {
                carrelloSvc.rimuoviProdotto(carrello, idProdotto);
            } else {
                // Per cambiare quantità: rimuovi e riaggiungi con la nuova qta (rispetta stock)
                carrelloSvc.rimuoviProdotto(carrello, idProdotto);
                carrelloSvc.aggiungiProdotto(carrello, idProdotto, nuovaQuantita);
            }
        } catch (NumberFormatException e) {
            session.setAttribute("erroreCarrello", "Quantità non valida.");
        } catch (RisorsaNonTrovataException e) {
            session.setAttribute("erroreCarrello", "Prodotto non più disponibile, rimosso dal carrello.");
            carrello = (Carrello) session.getAttribute("carrello");
            if (carrello != null) {
                try { carrelloSvc.rimuoviProdotto(carrello, Integer.parseInt(request.getParameter("id"))); } catch (Exception ignored) {}
            }
        } catch (Exception e) {
            session.setAttribute("erroreCarrello", "Errore aggiornamento quantità.");
        }

        response.sendRedirect(request.getContextPath() + "/carrello");
    }
}
=======
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.Carrello;

@WebServlet("/AggiornaQuantita")
public class AggiornaQuantitaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        elaboraRichiesta(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        elaboraRichiesta(request, response);
    }
    
    private void elaboraRichiesta(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            int idProdotto = Integer.parseInt(request.getParameter("id"));
            int nuovaQuantita = Integer.parseInt(request.getParameter("quantita"));
            
            HttpSession session = request.getSession();
            Carrello carrello = (Carrello) session.getAttribute("carrello");
            
            if (carrello != null) {
                if (nuovaQuantita <= 0) {
                    carrello.rimuoviProdotto(idProdotto);
                } else {
                    carrello.aggiornaQuantita(idProdotto, nuovaQuantita);
                }
            }
        } catch (Exception e) {
            System.err.println("Errore nell'aggiornamento della quantità.");
        }
        
        response.sendRedirect(request.getContextPath() + "/carrello");
    }
}
>>>>>>> refs/remotes/origin/main
