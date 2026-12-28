package it.unisa.wondervault.utenti;

import it.unisa.wondervault.bean.Indirizzo;
import it.unisa.wondervault.bean.Utente;
import it.unisa.wondervault.bean.Ruolo;
import it.unisa.wondervault.eccezioni.WonderVaultException.*;
import jakarta.servlet.http.HttpSession;

import java.util.List;

/**
 * Facade SS3 Gestione Utenti: registrazione, autenticazione, rubrica indirizzi,
 * controllo degli accessi (RBAC) - UC-1, UC-2, UC-3.
 */
public interface GestioneUtenti {

    Utente registraCliente(String nome, String cognome, String email, String password)
            throws DatiNonValidiException, EmailGiaRegistrataException;

    Utente autentica(String email, String password) throws AccessoNegatoException;

    void logout(HttpSession sessione);

    List<Indirizzo> elencaIndirizzi(int idCliente) throws RisorsaNonTrovataException;

    Indirizzo aggiungiIndirizzo(int idCliente, Indirizzo dati)
            throws DatiNonValidiException, RisorsaNonTrovataException;

    void modificaIndirizzo(int idCliente, int idIndirizzo, Indirizzo dati)
            throws DatiNonValidiException, RisorsaNonTrovataException;

    boolean verificaAutorizzazione(Ruolo ruolo, String risorsa);
}
