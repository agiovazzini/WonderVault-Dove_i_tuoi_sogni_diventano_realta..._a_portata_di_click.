package it.unisa.wondervault.bean;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Carrello di sessione (volatile, non persistente). Le righe sono indicizzate da idProdotto.
 * Le operazioni che lo modificano devono essere sincronizzate sull'oggetto Carrello.
 */
public class Carrello implements Serializable {

    private static final long serialVersionUID = 1L;

    private final Map<Integer, RigaCarrello> righe = new HashMap<>();
    private CodiceSconto codice; // facoltativo

    public Map<Integer, RigaCarrello> getRighe() { return righe; }

    /** Quantità totale di un prodotto già presente nel carrello (0 se assente). */
    public int quantitaDi(int idProdotto) {
        RigaCarrello r = righe.get(idProdotto);
        return (r != null) ? r.getQuantita() : 0;
    }

    public RigaCarrello getRiga(int idProdotto) { return righe.get(idProdotto); }

    public void putRiga(int idProdotto, RigaCarrello riga) { righe.put(idProdotto, riga); }

    public void removeRiga(int idProdotto) { righe.remove(idProdotto); }

    public void clear() { righe.clear(); }

    public boolean isEmpty() { return righe.isEmpty(); }

    public int size() { return righe.size(); }

    public int getSize() { return righe.size(); }

    public List<RigaCarrello> getRigheList() { return new ArrayList<>(righe.values()); }

    public CodiceSconto getCodice() { return codice; }
    public void setCodice(CodiceSconto codice) { this.codice = codice; }

    public boolean hasCodice() { return codice != null; }

    /** Svuota il carrello e rimuove il codice sconto (chiamato al checkout UC-9). */
    public void svuota() {
        righe.clear();
        codice = null;
    }

    /** Subtotale: somma di quantità per prezzo corrente (2 decimali). */
    public BigDecimal calcolaSubtotale() {
        BigDecimal subtotale = BigDecimal.ZERO;
        for (RigaCarrello r : righe.values()) {
            if (r.getProdotto() != null && r.getProdotto().getPrezzo() != null) {
                subtotale = subtotale.add(r.getImporto());
            }
        }
        return subtotale.setScale(2, java.math.RoundingMode.HALF_UP);
    }
}
