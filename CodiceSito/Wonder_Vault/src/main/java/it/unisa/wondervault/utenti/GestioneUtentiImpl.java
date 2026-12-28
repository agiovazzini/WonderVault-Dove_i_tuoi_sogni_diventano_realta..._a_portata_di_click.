package it.unisa.wondervault.utenti;

import it.unisa.wondervault.bean.Cliente;
import it.unisa.wondervault.bean.Indirizzo;
import it.unisa.wondervault.bean.Utente;
import it.unisa.wondervault.bean.Ruolo;
import it.unisa.wondervault.eccezioni.WonderVaultException.*;
import it.unisa.wondervault.persistenza.IndirizzoDAO;
import it.unisa.wondervault.persistenza.UtenteDAO;
import it.unisa.wondervault.security.BCrypt;
import it.unisa.wondervault.bean.Formati;

import jakarta.servlet.http.HttpSession;

import java.util.ArrayList;
import java.util.List;

/**
 * Realizzazione di GestioneUtenti. Usa UtenteDAO e IndirizzoDAO.
 * Le password sono salvate come hash bcrypt (mai in chiaro).
 */
public class GestioneUtentiImpl implements GestioneUtenti {

    private final UtenteDAO utenteDAO = new UtenteDAO();
    private final IndirizzoDAO indirizzoDAO = new IndirizzoDAO();

    @Override
    public Utente registraCliente(String nome, String cognome, String email, String password)
            throws DatiNonValidiException, EmailGiaRegistrataException {

        List<String> campi = new ArrayList<>();
        if (!Formati.nomeValido(nome)) campi.add("nome");
        if (!Formati.cognomeValido(cognome)) campi.add("cognome");
        if (!Formati.emailValida(email)) campi.add("email");
        if (!Formati.passwordValida(password)) campi.add("password");
        if (!campi.isEmpty()) {
            throw new DatiNonValidiException(campi, "Uno o più campi non rispettano il formato richiesto");
        }

        String emailNorm = email.toLowerCase().trim();
        if (utenteDAO.trovaPerEmail(emailNorm) != null) {
            throw new EmailGiaRegistrataException("L'e-mail è già in uso");
        }

        Cliente cliente = new Cliente();
        cliente.setNome(nome.trim());
        cliente.setCognome(cognome.trim());
        cliente.setEmail(emailNorm);
        cliente.setPasswordHash(BCrypt.hashpw(password));
        utenteDAO.salva(cliente);
        return cliente;
    }

    @Override
    public Utente autentica(String email, String password) throws AccessoNegatoException {
        if (email == null || password == null) {
            throw new AccessoNegatoException("username o password non valide");
        }
        String emailNorm = email.toLowerCase().trim();
        Utente u = utenteDAO.trovaPerEmail(emailNorm);
        if (u == null || !u.verificaPassword(password)) {
            // messaggio generico: non rivela se l'email esiste
            throw new AccessoNegatoException("username o password non valide");
        }
        return u;
    }

    @Override
    public void logout(HttpSession sessione) {
        if (sessione != null) {
            sessione.invalidate();
        }
    }

    @Override
    public List<Indirizzo> elencaIndirizzi(int idCliente) throws RisorsaNonTrovataException {
        if (utenteDAO.trovaPerId(idCliente) == null) {
            throw new RisorsaNonTrovataException("Cliente non trovato");
        }
        List<Indirizzo> lista = indirizzoDAO.trovaPerCliente(idCliente);
        return lista != null ? lista : new ArrayList<>();
    }

    @Override
    public Indirizzo aggiungiIndirizzo(int idCliente, Indirizzo dati)
            throws DatiNonValidiException, RisorsaNonTrovataException {
        if (utenteDAO.trovaPerId(idCliente) == null) {
            throw new RisorsaNonTrovataException("Cliente non trovato");
        }
        if (!Formati.indirizzoValido(dati)) {
            List<String> campi = new ArrayList<>();
            if (!Formati.destinatarioValido(dati.getDestinatario())) campi.add("destinatario");
            if (!Formati.viaValido(dati.getVia())) campi.add("via");
            if (!Formati.civicoValido(dati.getCivico())) campi.add("civico");
            if (!Formati.capValido(dati.getCap())) campi.add("cap");
            if (!Formati.cittaValido(dati.getCitta())) campi.add("città");
            if (!Formati.provinciaValido(dati.getProvincia())) campi.add("provincia");
            if (!Formati.nazioneValido(dati.getNazione())) campi.add("nazione");
            throw new DatiNonValidiException(campi, "Indirizzo non valido");
        }
        dati.setIdUtente(idCliente);
        return indirizzoDAO.salva(dati);
    }

    @Override
    public void modificaIndirizzo(int idCliente, int idIndirizzo, Indirizzo dati)
            throws DatiNonValidiException, RisorsaNonTrovataException {
        if (utenteDAO.trovaPerId(idCliente) == null) {
            throw new RisorsaNonTrovataException("Cliente non trovato");
        }
        Indirizzo esistente = indirizzoDAO.trovaPerId(idIndirizzo);
        if (esistente == null || esistente.getIdUtente() != idCliente) {
            throw new RisorsaNonTrovataException("Indirizzo non trovato o non appartenente al cliente");
        }
        if (!Formati.indirizzoValido(dati)) {
            List<String> campi = new ArrayList<>();
            if (!Formati.destinatarioValido(dati.getDestinatario())) campi.add("destinatario");
            if (!Formati.viaValido(dati.getVia())) campi.add("via");
            if (!Formati.civicoValido(dati.getCivico())) campi.add("civico");
            if (!Formati.capValido(dati.getCap())) campi.add("cap");
            if (!Formati.cittaValido(dati.getCitta())) campi.add("città");
            if (!Formati.provinciaValido(dati.getProvincia())) campi.add("provincia");
            if (!Formati.nazioneValido(dati.getNazione())) campi.add("nazione");
            throw new DatiNonValidiException(campi, "Indirizzo non valido");
        }
        dati.setId(idIndirizzo);
        dati.setIdUtente(idCliente);
        indirizzoDAO.aggiorna(dati);
    }

    @Override
    public boolean verificaAutorizzazione(Ruolo ruolo, String risorsa) {
        if (risorsa == null) return false;
        // Amministratore è super-utente
        if (ruolo == Ruolo.AMMINISTRATORE) return true;
        if (ruolo == null) {
            // Guest: solo risorse pubbliche
            return isPubblica(risorsa);
        }
        if (ruolo == Ruolo.CLIENTE) {
            return isPubblica(risorsa) || isAreaCliente(risorsa);
        }
        if (ruolo == Ruolo.GESTORE_MAGAZZINO) {
            return isPubblica(risorsa) || isAreaGestore(risorsa);
        }
        return false;
    }

    private boolean isPubblica(String r) {
        return r.equals("/home") || r.equals("/catalogo") || r.equals("/CercaProdottiServlet")
            || r.startsWith("/catalogo") || r.startsWith("/AggiungiAlCarrello")
            || r.startsWith("/AggiornaQuantita") || r.startsWith("/RimuoviDalCarrello")
            || r.startsWith("/SvuotaCarrello") || r.equals("/carrello")
            || r.equals("/login") || r.equals("/registrazione") || r.equals("/logout")
            || r.startsWith("/images/") || r.startsWith("/styles/") || r.startsWith("/scripts/");
    }

    private boolean isAreaCliente(String r) {
        return r.equals("/checkout") || r.equals("/area-personale")
            || r.startsWith("/area-personale") || r.startsWith("/AreaPersonaleServlet")
            || r.startsWith("/ApplicaCodiceSconto");
    }

    private boolean isAreaGestore(String r) {
        return r.startsWith("/admin/") || r.equals("/admin/dashboard")
            || r.equals("/admin/catalogo") || r.equals("/admin/ordini")
            || r.startsWith("/AggiornaQuantita") // gestore può aggiornare scorte
            || r.startsWith("/admin/monitoraggio");
    }
}
