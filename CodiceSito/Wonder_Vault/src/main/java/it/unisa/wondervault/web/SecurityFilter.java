package it.unisa.wondervault.web;

import it.unisa.wondervault.bean.Ruolo;
import it.unisa.wondervault.utenti.GestioneUtenti;
import it.unisa.wondervault.utenti.GestioneUtentiImpl;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Filter di sicurezza: applica l'ACL (ruolo ammesso per URL) prima di ogni
 * servlet protetta. Ruolo null = Guest. L'Amministratore è super-utente.
 * In caso di negato: redirect al login per i Guest, errore 403 per gli
 * autenticati non autorizzati.
 */
@WebFilter("/*")
public class SecurityFilter implements Filter {

    private GestioneUtenti gestioneUtenti;

    @Override
    public void init(FilterConfig config) throws ServletException {
        this.gestioneUtenti = new GestioneUtentiImpl();
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;
        String path = request.getServletPath();
        System.out.println("[SECURITY] path=" + path + " query=" + request.getQueryString());

        // Risorse statiche e pubbliche: sempre consentite
        if (isStatico(path) || isPubblica(path)) {
            chain.doFilter(req, res);
            return;
        }

        HttpSession session = request.getSession(false);
        Ruolo ruolo = null;
        if (session != null) {
            Object r = session.getAttribute("ruolo");
            if (r instanceof Ruolo) {
                ruolo = (Ruolo) r;
            } else if (r instanceof String) {
                try { ruolo = Ruolo.valueOf(((String) r).toUpperCase()); } catch (Exception ignored) {}
            }
        }

        boolean consentito = gestioneUtenti.verificaAutorizzazione(ruolo, path);
        System.out.println("[SECURITY] ruolo=" + ruolo + " consentito=" + consentito);

        if (!consentito) {
            if (ruolo == null) {
                // Guest su URL riservato: redirect al login preserving l'URL richiesto
                response.sendRedirect(request.getContextPath() + "/login?redirect=" + path);
            } else {
                // Autenticato ma non autorizzato: 403
                response.sendError(HttpServletResponse.SC_FORBIDDEN);
            }
            return;
        }

        chain.doFilter(req, res);
    }

    @Override
    public void destroy() {
    }

    private boolean isStatico(String path) {
        return path.startsWith("/styles/") || path.startsWith("/scripts/")
            || path.startsWith("/images/") || path.contains(".");
    }

    private boolean isPubblica(String path) {
        return path.equals("/home") || path.equals("/catalogo")
            || path.equals("/prodotto")
            || path.equals("/CercaProdottiServlet") || path.equals("/login")
            || path.equals("/registrazione") || path.equals("/logout")
            || path.startsWith("/catalogo") || path.startsWith("/AggiungiAlCarrello")
            || path.startsWith("/AggiornaQuantita") || path.startsWith("/RimuoviDalCarrello")
            || path.startsWith("/SvuotaCarrello") || path.equals("/carrello")
            || path.equals("/") || path.isEmpty();
    }
}
