package control;

<<<<<<< HEAD
import it.unisa.wondervault.bean.Categoria;
import it.unisa.wondervault.bean.DatiProdotto;
import it.unisa.wondervault.bean.Franchise;
import it.unisa.wondervault.bean.ImmagineProdotto;
import it.unisa.wondervault.bean.Prodotto;
import it.unisa.wondervault.bean.Utente;
import it.unisa.wondervault.bean.Ruolo;
import it.unisa.wondervault.catalogo.GestioneCatalogo;
import it.unisa.wondervault.catalogo.GestioneCatalogoImpl;
import it.unisa.wondervault.eccezioni.WonderVaultException.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/admin/catalogo")
@jakarta.servlet.annotation.MultipartConfig
public class AdminCatalogoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final GestioneCatalogo catalogo = new GestioneCatalogoImpl();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Utente utente = (session != null) ? (Utente) session.getAttribute("utenteLoggato") : null;
        if (utente == null || (utente.getRuolo() != Ruolo.AMMINISTRATORE && utente.getRuolo() != Ruolo.GESTORE_MAGAZZINO)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        String azione = request.getParameter("azione");
        String sku = request.getParameter("sku");

        try {
            if ("modifica".equals(azione) && sku != null) {
                Prodotto p = catalogo.cercaPerSku(sku);
                request.setAttribute("prodottoModifica", p);
            } else if ("disattiva".equals(azione) && sku != null) {
                catalogo.disattivaProdotto(sku);
                session.setAttribute("messaggioCarrello", "Prodotto disattivato.");
            }
        } catch (StatoNonValidoException e) {
            session.setAttribute("erroreCarrello", "Prodotto già disattivato.");
        } catch (Exception e) {
            session.setAttribute("erroreCarrello", e.getMessage());
        }

        // Lista prodotti (tutti, inclusi disattivati per admin)
        List<Prodotto> prodotti = new ArrayList<>();
        // Usiamo cercaPerSku solo per singolo; per lista usiamo filtra vuoto (solo attivi)
        try {
            prodotti = catalogo.filtra(new it.unisa.wondervault.bean.FiltroCatalogo(), 1);
        } catch (Exception ignored) {}

        List<Categoria> categorie = catalogo.elencaCategorie();
        List<Franchise> franchise = catalogo.elencaFranchise();

        request.setAttribute("prodotti", prodotti);
        request.setAttribute("categorie", categorie);
        request.setAttribute("franchise", franchise);
        request.setAttribute("paginaAttiva", "adminCatalogo");

        request.getRequestDispatcher("/WEB-INF/view/admin/gestioneCatalogo.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Utente utente = (session != null) ? (Utente) session.getAttribute("utenteLoggato") : null;
        if (utente == null || utente.getRuolo() != Ruolo.AMMINISTRATORE) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        String azione = request.getParameter("azione");
        try {
            if ("crea".equals(azione)) {
                DatiProdotto dati = new DatiProdotto();
                dati.setSku(request.getParameter("sku"));
                dati.setTitolo(request.getParameter("titolo"));
                dati.setDescrizione(request.getParameter("descrizione"));
                dati.setPrezzo(new BigDecimal(request.getParameter("prezzo")));
                dati.setIdCategoria(Integer.parseInt(request.getParameter("idCategoria")));
                String f = request.getParameter("idFranchise");
                dati.setIdFranchise(f == null || f.isEmpty() ? null : Integer.parseInt(f));
                dati.setQuantitaIniziale(Integer.parseInt(request.getParameter("quantitaIniziale")));

                ImmagineProdotto img = new ImmagineProdotto();
                img.setUrl(request.getParameter("immagineUrl") != null ? request.getParameter("immagineUrl") : "images/default.png");
                img.setPrincipale(true);
                List<ImmagineProdotto> immagini = new ArrayList<>();
                immagini.add(img);
                dati.setImmagini(immagini);

                catalogo.aggiungiProdotto(dati);
                session.setAttribute("messaggioCarrello", "Prodotto creato.");
            } else if ("modifica".equals(azione)) {
                String sku = request.getParameter("sku");
                DatiProdotto dati = new DatiProdotto();
                dati.setTitolo(request.getParameter("titolo"));
                dati.setDescrizione(request.getParameter("descrizione"));
                dati.setPrezzo(new BigDecimal(request.getParameter("prezzo")));
                dati.setIdCategoria(Integer.parseInt(request.getParameter("idCategoria")));
                String f = request.getParameter("idFranchise");
                dati.setIdFranchise(f == null || f.isEmpty() ? null : Integer.parseInt(f));
                catalogo.modificaProdotto(sku, dati);
                session.setAttribute("messaggioCarrello", "Prodotto modificato.");
            }
        } catch (DatiNonValidiException | SkuDuplicatoException | RisorsaNonTrovataException e) {
            session.setAttribute("erroreCarrello", e.getMessage());
        } catch (Exception e) {
            session.setAttribute("erroreCarrello", "Errore: " + e.getMessage());
        }
        response.sendRedirect(request.getContextPath() + "/admin/catalogo");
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

import dao.ProdottoDAO;
import model.Prodotto;

@WebServlet("/admin/catalogo")
@jakarta.servlet.annotation.MultipartConfig
public class AdminCatalogoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    	HttpSession session = request.getSession(false);
	    	if (session == null || session.getAttribute("sessionToken") == null || !"admin".equals(session.getAttribute("ruolo"))) {
	    	    response.sendError(HttpServletResponse.SC_FORBIDDEN);
	    	    return;
	    	}

        ProdottoDAO dao = new ProdottoDAO();
        String action = request.getParameter("action");
        
        // CANCELLAZIONE PRODOTTO
        if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            dao.eliminaProdotto(id);
            response.sendRedirect(request.getContextPath() + "/admin/catalogo");
            return;
        }
        
        // MODIFICA: CARICA I DATI NEL FORM
        String idModifica = request.getParameter("idModifica");
        if (idModifica != null) {
            Prodotto prodDaModificare = dao.getProdottoById(Integer.parseInt(idModifica));
            request.setAttribute("prodottoSelezionato", prodDaModificare);
        }

        List<Prodotto> tuttiIProdotti = dao.getAllProdotti();
        request.setAttribute("prodotti", tuttiIProdotti);
        request.getRequestDispatcher("/WEB-INF/view/admin/gestioneCatalogo.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        
        System.out.println("Sessione trovata: " + (session != null));
        if(session != null) {
            System.out.println("Ruolo in sessione: " + session.getAttribute("ruolo"));
        }
        
        if (session == null || !"admin".equals(session.getAttribute("ruolo"))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        ProdottoDAO dao = new ProdottoDAO();

        String idStr = request.getParameter("id");
        String nome = request.getParameter("nome");
        String descrizione = request.getParameter("descrizione");
        String prezzoStr = request.getParameter("prezzo");
        String qtaStr = request.getParameter("quantita");
        String categoria = request.getParameter("categoria");
        String franchise = request.getParameter("franchise");
        String badge = request.getParameter("badge");

        // Gestione Immagine
        jakarta.servlet.http.Part filePart = request.getPart("immagine");
        String imgUrl = request.getParameter("vecchiaImmagine"); // URL esistente di default

        if (filePart != null && filePart.getSize() > 0) {
            String fileName = filePart.getSubmittedFileName();
            
           
            if (fileName != null && !fileName.trim().isEmpty()) {
                //Definizione percorso esatto della cartella "images" nel server
                String cartellaImages = getServletContext().getRealPath("") + java.io.File.separator + "images";
                java.io.File directory = new java.io.File(cartellaImages);
                
                // Se la cartella non esiste, la creiamo
                if (!directory.exists()) {
                    directory.mkdirs(); // Crea la cartella e tutte le sottocartelle necessarie
                }
                
                String uploadPath = cartellaImages + java.io.File.separator + fileName;
                filePart.write(uploadPath);
                
                // Aggiorniamo l'URL per il database
                imgUrl = "images/" + fileName;
            }
        }

        // Costruzione oggetto Prodotto
        Prodotto p = new Prodotto();
        p.setNome(nome);
        p.setDescrizione(descrizione);
        p.setPrezzo(Double.parseDouble(prezzoStr));
        p.setQuantitaMagazzino(Integer.parseInt(qtaStr));
        p.setImmagineUrl(imgUrl);
        p.setCategoria(categoria);
        p.setFranchise((franchise == null || franchise.trim().isEmpty()) ? "Disney" : franchise.trim());
        p.setBadge((badge == null || badge.trim().isEmpty()) ? null : badge.trim());

        if (idStr == null || idStr.trim().isEmpty()) {
            dao.inserisciProdotto(p);
            session.setAttribute("messaggioSuccesso", "Prodotto aggiunto correttamente!");
        } else {
            p.setId(Integer.parseInt(idStr));
            dao.modificaProdotto(p);
            session.setAttribute("messaggioSuccesso", "Prodotto aggiornato correttamente!");
        }

        response.sendRedirect(request.getContextPath() + "/admin/catalogo");
    }
}
>>>>>>> refs/remotes/origin/main
