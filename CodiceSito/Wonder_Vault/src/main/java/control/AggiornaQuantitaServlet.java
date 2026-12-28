package control;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.ProdottoDAO;
import model.Carrello;
import model.ItemCarrello;
import model.Prodotto;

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
                    Prodotto p = new ProdottoDAO().getProdottoById(idProdotto);
                    ItemCarrello item = carrello.getItem(idProdotto);

                    if (p == null) {
                        carrello.rimuoviProdotto(idProdotto);
                        session.setAttribute("erroreCarrello", "Il prodotto non è più disponibile ed è stato rimosso dal carrello.");
                    } else if (p.getQuantitaMagazzino() <= 0) {
                        carrello.rimuoviProdotto(idProdotto);
                        session.setAttribute("erroreCarrello",
                                "Il prodotto \"" + p.getNome() + "\" è esaurito ed è stato rimosso dal carrello.");
                    } else if (item != null) {
                        int disponibili = p.getQuantitaMagazzino();
                        int quantitaFinale = Math.min(nuovaQuantita, disponibili);
                        item.setProdotto(p);
                        item.setQuantita(quantitaFinale);

                        if (nuovaQuantita > disponibili) {
                            session.setAttribute("erroreCarrello",
                                    "Quantità massima disponibile per \"" + p.getNome() + "\": " + disponibili
                                            + ". La quantità nel carrello è stata aggiornata.");
                        }
                    } else {
                        carrello.aggiornaQuantita(idProdotto, Math.min(nuovaQuantita, p.getQuantitaMagazzino()));
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Errore nell'aggiornamento della quantità.");
        }
        
        response.sendRedirect(request.getContextPath() + "/carrello");
    }
}