package control;

import it.unisa.wondervault.bean.FiltroCatalogo;
import it.unisa.wondervault.bean.Prodotto;
import it.unisa.wondervault.catalogo.GestioneCatalogo;
import it.unisa.wondervault.catalogo.GestioneCatalogoImpl;
import it.unisa.wondervault.eccezioni.WonderVaultException.RisorsaNonTrovataException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Pagina di dettaglio di un prodotto (UC-4): mostra immagini, descrizione,
 * prezzo, categoria, franchise e disponibilita, con aggiunta al carrello.
 */
@WebServlet("/prodotto")
public class DettaglioProdottoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final GestioneCatalogo catalogo = new GestioneCatalogoImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idParam = request.getParameter("id");
        int id;
        try {
            id = Integer.parseInt(idParam);
        } catch (Exception e) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        Prodotto prodotto;
        try {
            prodotto = catalogo.dettaglioProdotto(id);
        } catch (RisorsaNonTrovataException e) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        } catch (Exception e) {
            throw new ServletException("Errore nel caricamento del prodotto", e);
        }

        List<Prodotto> correlati = caricaCorrelati(prodotto);

        request.setAttribute("prodotto", prodotto);
        request.setAttribute("prodottiCorrelati", correlati);
        request.setAttribute("paginaAttiva", "catalogo");
        request.getRequestDispatcher("/WEB-INF/view/dettaglioProdotto.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    /**
     * Seleziona fino a 4 prodotti correlati: prima della stessa categoria,
     * poi della stessa franchise, infine dal resto del catalogo.
     */
    private List<Prodotto> caricaCorrelati(Prodotto prodotto) {
        List<Prodotto> correlati = new ArrayList<>();
        try {
            if (prodotto.getCategoria() != null) {
                FiltroCatalogo perCategoria = new FiltroCatalogo();
                perCategoria.setIdCategoria(prodotto.getCategoria().getId());
                aggiungiUnici(correlati, catalogo.filtra(perCategoria, 1), prodotto.getId());
            }
        } catch (Exception ignored) {
            // I prodotti correlati non devono bloccare la pagina di dettaglio.
        }
        try {
            if (correlati.size() < 4 && prodotto.getFranchise() != null) {
                FiltroCatalogo perFranchise = new FiltroCatalogo();
                perFranchise.setIdFranchise(prodotto.getFranchise().getId());
                aggiungiUnici(correlati, catalogo.filtra(perFranchise, 1), prodotto.getId());
            }
        } catch (Exception ignored) {
            // Ignora: si prosegue con il riempimento generico.
        }
        try {
            if (correlati.size() < 4) {
                aggiungiUnici(correlati, catalogo.filtra(new FiltroCatalogo(), 1), prodotto.getId());
            }
        } catch (Exception ignored) {
            // Ignora: al massimo la sezione correlati resta parziale.
        }
        return correlati;
    }

    private void aggiungiUnici(List<Prodotto> destinazione, List<Prodotto> candidati, int idEscluso) {
        if (candidati == null) {
            return;
        }
        for (Prodotto candidato : candidati) {
            if (candidato.getId() == idEscluso) {
                continue;
            }
            boolean presente = false;
            for (Prodotto giaAggiunto : destinazione) {
                if (giaAggiunto.getId() == candidato.getId()) {
                    presente = true;
                    break;
                }
            }
            if (!presente) {
                destinazione.add(candidato);
            }
            if (destinazione.size() >= 4) {
                return;
            }
        }
    }
}
